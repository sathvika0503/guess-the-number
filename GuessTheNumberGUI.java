import javax.swing.*;
import java.util.Random;

public class GuessTheNumberGUI {

    public static void main(String[] args) {

        Random rand = new Random();
        int totalScore = 0;
        int rounds = 3;

        JOptionPane.showMessageDialog(null, "🎯 Welcome to Guess the Number Game!");

        for (int i = 1; i <= rounds; i++) {

            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessed = false;

            JOptionPane.showMessageDialog(null,
                    "🔁 Round " + i + "\nGuess a number between 1 and 100\nAttempts: " + maxAttempts);

            while (attempts < maxAttempts) {

                String input = JOptionPane.showInputDialog("Enter your guess:");

                // Handle cancel or empty input
                if (input == null) {
                    JOptionPane.showMessageDialog(null, "Game exited!");
                    System.exit(0);
                }

                int guess;

                try {
                    guess = Integer.parseInt(input);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "⚠️ Please enter a valid number!");
                    continue;
                }

                attempts++;

                if (guess == number) {
                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;

                    JOptionPane.showMessageDialog(null,
                            "🎉 Correct!\nAttempts: " + attempts +
                            "\n⭐ Points earned: " + points);

                    guessed = true;
                    break;

                } else if (guess < number) {
                    JOptionPane.showMessageDialog(null, "📉 Too low!");
                } else {
                    JOptionPane.showMessageDialog(null, "📈 Too high!");
                }
            }

            if (!guessed) {
                JOptionPane.showMessageDialog(null,
                        "❌ Out of attempts!\nThe number was: " + number);
            }
        }

        JOptionPane.showMessageDialog(null,
                "🏁 Game Over!\n🏆 Total Score: " + totalScore);
    }
}