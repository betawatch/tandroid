// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
