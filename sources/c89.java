// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i89 b;

    public /* synthetic */ c89(i89 i89Var, byte b) {
        this.a = b;
        this.b = i89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i89 i89Var = this.b;
        switch (b) {
            case 0:
                if (i89Var.h == null && i89Var.d != null && !i89Var.isFinished && i89Var.getParentActivity() != null) {
                    i89Var.o0(i89Var.d.H0(), 0.0f, true);
                    i89Var.h.setVisibility(4);
                    g24 g24Var = i89Var.y;
                    if (g24Var != null) {
                        g24Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                g24 g24Var2 = i89Var.y;
                if (g24Var2 != null) {
                    g24Var2.invalidate();
                }
                i89Var.v0();
                break;
            default:
                i89Var.t0();
                break;
        }
    }
}
