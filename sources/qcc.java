// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qcc extends e08 {
    public final op5 c;

    public qcc(String str, rb9 rb9Var) {
        super(str, null, false, 1);
        this.c = op5.q(rb9Var);
    }

    @Override // e08, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        op5 op5Var = this.c;
        if (op5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + op5Var;
    }
}
