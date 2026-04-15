public class GradeCalculator {

    public static String classify(double score) {
        if (score < 0 || score > 10) {
            return "Invalid";
        }

        if (score >= 8.5) {
            return "A";
        } else if (score >= 7) {
            return "B";
        } else if (score >= 5.5) {
            return "C";
        } else if (score >= 4) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        for (double i = 0; i <= 10; i += 1.0) {
            System.out.println(i + " -> " + classify(i));
        }
    }
}