// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class d51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d51(String str, c51 c51Var) {
        super(r2.toString());
        StringBuilder m = o40.m(str, ", frames: ");
        m.append(c51Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d51(String str, c51 c51Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder m = o40.m(str, ", frames: ");
        m.append(c51Var.a());
    }
}
