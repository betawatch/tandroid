// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class n49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t49 b;

    public /* synthetic */ n49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                t49Var.h0 = true;
                break;
            case 1:
                t49Var.w();
                break;
            default:
                if (!t49Var.n0) {
                    e07 e07Var = t49Var.M;
                    e07Var.getClass();
                    e07Var.p(t49Var);
                    break;
                }
                break;
        }
    }
}
