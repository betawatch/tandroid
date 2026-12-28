// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb7 b;

    public /* synthetic */ mb7(nb7 nb7Var, byte b) {
        this.a = b;
        this.b = nb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nb7 nb7Var = this.b;
        switch (b) {
            case 0:
                if (nb7Var.W != -1) {
                    yv7.f(nb7Var.Y.g0.x).j(nb7Var.W);
                    nb7Var.W = -1;
                    break;
                }
                break;
            case 1:
                nb7Var.Y.i();
                break;
            default:
                if (nb7Var.W != -1) {
                    yv7.f(nb7Var.Y.g0.x).j(nb7Var.W);
                    nb7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
