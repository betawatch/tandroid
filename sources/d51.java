// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
