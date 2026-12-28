// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class l51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l51(String str, k51 k51Var) {
        super(r2.toString());
        StringBuilder l = h50.l(str, ", frames: ");
        l.append(k51Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l51(String str, k51 k51Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = h50.l(str, ", frames: ");
        l.append(k51Var.a());
    }
}
