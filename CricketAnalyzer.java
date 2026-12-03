
import java.util.Scanner;

public class CricketAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalRuns = 0;
        int wickets = 0;
        int balls = 0;

        System.out.println("===== CRICKET ANALYZER =====");

        System.out.print("Enter number of balls: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nBall " + i);
            System.out.println("0 - Dot Ball");
            System.out.println("1 - Single Run");
            System.out.println("2 - Two Runs");
            System.out.println("3 - Three Runs");
            System.out.println("4 - Four");
            System.out.println("6 - Six");
            System.out.println("7 - Wicket");

            System.out.print("Enter result: ");
            int result = sc.nextInt();

            if (result == 7) {
                wickets++;
                balls++;
                System.out.println("WICKET!");
            } 
            else if (result == 0 || result == 1 ||
                     result == 2 || result == 3 ||
                     result == 4 || result == 6) {

                totalRuns += result;
                balls++;
            } 
            else {
                System.out.println("Invalid input!");
                i--;
                continue;
            }

            double overs = balls / 6 + (balls % 6) / 10.0;
            double runRate = totalRuns / (balls / 6.0);

            System.out.println("Score: " + totalRuns + "/" + wickets);
            System.out.println("Overs: " + overs);
            System.out.printf("Run Rate: %.2f%n", runRate);
        }

        System.out.println("\n===== FINAL SCORE =====");
        System.out.println("Total Runs: " + totalRuns);
        System.out.println("Wickets: " + wickets);
        System.out.println("Balls: " + balls);

        sc.close();
    }
}
