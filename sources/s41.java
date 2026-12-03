// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class s41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s41(String str, r41 r41Var) {
        super(r2.toString());
        StringBuilder l = z00.l(str, ", frames: ");
        l.append(r41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s41(String str, r41 r41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = z00.l(str, ", frames: ");
        l.append(r41Var.a());
    }
}
