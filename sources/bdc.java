// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bdc extends q08 {
    public final kq5 c;

    public bdc(String str, bc9 bc9Var) {
        super(str, null, false, 1);
        this.c = kq5.q(bc9Var);
    }

    @Override // q08, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        kq5 kq5Var = this.c;
        if (kq5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + kq5Var;
    }
}
