import java.util.Random;
import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {

        String[] quotes = {
                "The only way to do great work is to love what you do. - Steve Jobs",
                "We didn’t come this far just to come this far - Matthew Reilley",
                "Whether you think you can, or you think you can't--you're right. - Henry Ford",
                "The future belongs to those who believe in the beauty of their dreams. - Eleanor Roosevelt",
                "I attribute my success to this: I never gave or took any excuse. - Florence Nightingale ",
                "The only impossible journey is the one you never begin. - Tony Robbins",
                "In the end, we only regret the chances we didn't take. - Lewis Carroll",
                "Success is not final, failure is not fatal: it is the courage to continue that counts. - Winston Churchill",
                "Believe you can and you're halfway there. - Theodore Roosevelt",
                "The best time to plant a tree was 20 years ago. The second best time is now. - Chinese Proverb"
        };
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter a number between 1 and 10 to see a quote: ");
        int choice = scanner.nextInt();
            System.out.println("\nHere’s your quote:\n" + quotes[choice]);
    } catch(Exception e) {
        System.out.println("Invalid number choice! Please enter a valid number. ");
        System.out.print("\nWould you like to see another quote? (yes/no): ");
        String again = scanner.nextLine().trim().toLowerCase();
    }

}
