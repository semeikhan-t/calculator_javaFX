package com.example.calculator;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;

public class CalculatorApp extends Application {

    private TextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @Override
    public void start(Stage stage) {
        playMusic();

        display = new TextField();
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(80);
        display.setStyle(
                "-fx-font-size: 32px; " +
                        "-fx-background-radius: 10; " +
                        "-fx-background-color: #FFFFFF; " +
                        "-fx-border-color: #D0D0D0; " +
                        "-fx-border-radius: 10;"
        );

        GridPane buttons = createButtonGrid();
        buttons.setBackground(new Background(new BackgroundFill(
                Color.web("#F5F5F5"), CornerRadii.EMPTY, Insets.EMPTY
        )));

        BorderPane root = new BorderPane();
        root.setTop(display);
        BorderPane.setMargin(display, new Insets(15));
        root.setCenter(buttons);

        Scene scene = new Scene(root, 350, 500);
        stage.setTitle("Cool Calculator");
        stage.setScene(scene);
        stage.show();
    }

    private void playMusic() {
        try {
            String path = getClass().getResource("/Trollge Funk.mp3").toExternalForm();
            Media media = new Media(path);
            MediaPlayer player = new MediaPlayer(media);
            player.setVolume(0.3);
            player.play();
        } catch (Exception e) {
            System.out.println("Music error: " + e.getMessage());
        }
    }

    private GridPane createButtonGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));
        grid.setAlignment(Pos.CENTER);

        String[][] btnTexts = {
                {"7", "8", "9", "÷"},
                {"4", "5", "6", "×"},
                {"1", "2", "3", "-"},
                {"0", ".", "C", "+"},
                {"=", "", "", ""}
        };

        for (int r = 0; r < btnTexts.length; r++) {
            for (int c = 0; c < btnTexts[r].length; c++) {
                String text = btnTexts[r][c];
                if (text.isEmpty()) continue;

                Button btn = createButton(text);
                grid.add(btn, c, r);
            }
        }

        return grid;
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefSize(70, 70);
        btn.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-background-radius: 15;" +
                        "-fx-background-color: #FFFFFF;" +
                        "-fx-border-color: #CCCCCC;" +
                        "-fx-border-radius: 15;" +
                        "-fx-cursor: hand;"
        );

        btn.setOnAction(e -> onButtonClick(text));
        return btn;
    }

    private void onButtonClick(String text) {
        switch (text) {
            case "C":
                display.clear();
                firstNumber = 0;
                operator = "";
                startNewNumber = true;
                break;

            case "+":
            case "-":
            case "×":
            case "÷":
                if (!display.getText().isEmpty()) {
                    firstNumber = Double.parseDouble(display.getText());
                    operator = text;
                    startNewNumber = true;
                }
                break;

            case "=":
                if (!operator.isEmpty() && !display.getText().isEmpty()) {
                    double secondNumber = Double.parseDouble(display.getText());
                    double result = calculate(firstNumber, secondNumber, operator);
                    display.setText(format(result));
                    operator = "";
                    startNewNumber = true;
                }
                break;

            default:
                if (startNewNumber) {
                    display.clear();
                    startNewNumber = false;
                }

                if (text.equals(".") && display.getText().contains(".")) return;

                display.setText(display.getText() + text);
        }
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "×": return a * b;
            case "÷": return b == 0 ? 0 : a / b;
        }
        return 0;
    }

    private String format(double x) {
        if (x == (long) x) return String.valueOf((long) x);
        return String.valueOf(x);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
