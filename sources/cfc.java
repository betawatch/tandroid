// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cfc extends p28 {
    public final pr5 c;

    public cfc(String str, ce9 ce9Var) {
        super(str, null, false, 1);
        this.c = pr5.q(ce9Var);
    }

    @Override // p28, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        pr5 pr5Var = this.c;
        if (pr5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + pr5Var;
    }
}
