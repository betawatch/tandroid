// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fic extends r58 {
    public final bu5 c;

    public fic(String str, dh9 dh9Var) {
        super(str, null, false, 1);
        this.c = bu5.q(dh9Var);
    }

    @Override // r58, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        bu5 bu5Var = this.c;
        if (bu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + bu5Var;
    }
}
