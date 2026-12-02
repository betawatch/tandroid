// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
