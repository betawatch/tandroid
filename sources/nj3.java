// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj3 b;

    public /* synthetic */ nj3(zj3 zj3Var, byte b) {
        this.a = b;
        this.b = zj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj3 zj3Var = this.b;
        switch (b) {
            case 0:
                zj3Var.p(true, false);
                break;
            case 1:
                ym5 ym5Var = zj3Var.N;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                zj3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                zj3Var.c();
                break;
        }
    }
}
