// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class efc extends q28 {
    public final or5 c;

    public efc(String str, de9 de9Var) {
        super(str, null, false, 1);
        this.c = or5.q(de9Var);
    }

    @Override // q28, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        or5 or5Var = this.c;
        if (or5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + or5Var;
    }
}
