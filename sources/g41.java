// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class g41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g41(String str, f41 f41Var) {
        super(r2.toString());
        StringBuilder l = m00.l(str, ", frames: ");
        l.append(f41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g41(String str, f41 f41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = m00.l(str, ", frames: ");
        l.append(f41Var.a());
    }
}
