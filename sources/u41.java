// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class u41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u41(String str, t41 t41Var) {
        super(r2.toString());
        StringBuilder l = b10.l(str, ", frames: ");
        l.append(t41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u41(String str, t41 t41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = b10.l(str, ", frames: ");
        l.append(t41Var.a());
    }
}
