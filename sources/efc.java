// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
