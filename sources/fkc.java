// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fkc extends v68 {
    public final yu5 c;

    public fkc(String str, ii9 ii9Var) {
        super(str, null, false, 1);
        this.c = yu5.q(ii9Var);
    }

    @Override // v68, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        yu5 yu5Var = this.c;
        if (yu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + yu5Var;
    }
}
