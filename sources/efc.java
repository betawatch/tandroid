// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
