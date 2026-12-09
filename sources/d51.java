// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class d51 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d51(String str, c51 c51Var) {
        super(r2.toString());
        StringBuilder l = k10.l(str, ", frames: ");
        l.append(c51Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d51(String str, c51 c51Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = k10.l(str, ", frames: ");
        l.append(c51Var.a());
    }
}
