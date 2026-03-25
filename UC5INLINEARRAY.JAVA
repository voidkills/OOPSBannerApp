public class UC5INLINEARRAY {
    public static void main(String[] args) {

        String[] lines = {
                String.join("   ", "  *****   ", "  *****   ", "*******   ", "  *****  "),
                String.join("   ", " *     *  ", " *     *  ", "*      *  ", " *     * "),
                String.join("   ", "*       * ", "*       * ", "*      *  ", "*        "),
                String.join("   ", "*       * ", "*       * ", "*******   ", "  *****  "),
                String.join("   ", "*       * ", "*       * ", "*         ", "       * "),
                String.join("   ", " *     *  ", " *     *  ", "*         ", " *     * "),
                String.join("   ", "  *****   ", "  *****   ", "*         ", "  *****  ")
        };

        for (String line : lines) {
            System.out.println(line); // or for(String line : lines)

        }
    }
}