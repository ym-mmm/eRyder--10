public class Feedback {
    private String firstName;
    private String lastName;
    private String email;
    private String completeFeedback;
    private String reviewID;
    private boolean longFeedback;

    public Feedback(String firstName, String lastName, String email){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
    }
    public void analyseFeedback(boolean isConcatenation,String sent1,String sent2,String sent3,String sent4,String sent5){
        if(isConcatenation){
            completeFeedback=feedbackUsingConcatenation(sent1,sent2,sent3,sent4,sent5);
        }else {
            completeFeedback = feedbackUsingStringBuilder(sent1, sent2, sent3, sent4, sent5).toString();

        }
        longFeedback=checkFeedbackLength(completeFeedback);
        createReviewID(firstName,lastName,completeFeedback);
    }
    private String feedbackUsingConcatenation(String sent1,String sent2,String sent3,String sent4,String sent5){
        String concatenatedFeedback=sent1+sent2+sent3+sent4+sent5;

        return concatenatedFeedback;
}


private StringBuilder feedbackUsingStringBuilder(String sent1, String sent2, String sent3, String sent4, String sent5) {
    StringBuilder sb = new StringBuilder();
    sb.append(sent1);
    sb.append(sent2);
    sb.append(sent3);
    sb.append(sent4);
    sb.append(sent5);
    return sb;
}


private boolean checkFeedbackLength(String feedback) {
    if (feedback.length() > 500) {
        longFeedback = true;
    } else {
        longFeedback = false;
    }
    return longFeedback;
}


private void createReviewID(String fn, String ln, String feedback) {

    String namePart = (fn + ln).substring(2, 6).toUpperCase();

    String feedbackPart = feedback.substring(10, 15).toLowerCase();

    String lengthPart = feedback.length() + "_";

    String timePart = String.valueOf(System.currentTimeMillis());

    reviewID = (namePart + feedbackPart + lengthPart + timePart).replace(" ", "");
}


@Override
public String toString() {
    return "First Name: " + firstName + "\n" +
            "Last Name: " + lastName + "\n" +
            "Email: " + email + "\n" +
            "Complete Feedback: " + completeFeedback + "\n" +
            "Is Long Feedback: " + longFeedback + "\n" +
            "Review ID: " + reviewID;
}



}

