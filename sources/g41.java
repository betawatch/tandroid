// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
