// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bde extends wd8 {
    public final r06 c;

    public bde(String str, up9 up9Var) {
        super(str, null, false, 1);
        this.c = r06.q(up9Var);
    }

    @Override // wd8, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        r06 r06Var = this.c;
        if (r06Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + r06Var;
    }
}
