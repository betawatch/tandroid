// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
