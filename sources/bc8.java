// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc8 b;

    public /* synthetic */ bc8(mc8 mc8Var, byte b) {
        this.a = b;
        this.b = mc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mc8 mc8Var = this.b;
        switch (b) {
            case 0:
                if (mc8Var.K) {
                    mc8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                mc8Var.h();
                break;
            default:
                int i = mc8.u0;
                mc8Var.h();
                break;
        }
    }
}
