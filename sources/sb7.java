// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb7 b;

    public /* synthetic */ sb7(tb7 tb7Var, byte b) {
        this.a = b;
        this.b = tb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tb7 tb7Var = this.b;
        switch (b) {
            case 0:
                if (tb7Var.W != -1) {
                    sv7.f(tb7Var.Y.d0.x).j(tb7Var.W);
                    tb7Var.W = -1;
                    break;
                }
                break;
            case 1:
                tb7Var.Y.i();
                break;
            default:
                if (tb7Var.W != -1) {
                    sv7.f(tb7Var.Y.d0.x).j(tb7Var.W);
                    tb7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
