// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nee extends we8 {
    public final t06 c;

    public nee(String str, tq9 tq9Var) {
        super(str, null, false, 1);
        this.c = t06.q(tq9Var);
    }

    @Override // we8, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        t06 t06Var = this.c;
        if (t06Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + t06Var;
    }
}
