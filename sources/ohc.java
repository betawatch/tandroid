// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ohc extends o48 {
    public final rs5 c;

    public ohc(String str, yf9 yf9Var) {
        super(str, null, false, 1);
        this.c = rs5.q(yf9Var);
    }

    @Override // o48, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        rs5 rs5Var = this.c;
        if (rs5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + rs5Var;
    }
}
