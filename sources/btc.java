// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class btc extends md8 {
    public final uz5 c;

    public btc(String str, hp9 hp9Var) {
        super(str, null, false, 1);
        this.c = uz5.q(hp9Var);
    }

    @Override // md8, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        uz5 uz5Var = this.c;
        if (uz5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + uz5Var;
    }
}
