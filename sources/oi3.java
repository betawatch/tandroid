// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi3 b;

    public /* synthetic */ oi3(zi3 zi3Var, byte b) {
        this.a = b;
        this.b = zi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zi3 zi3Var = this.b;
        switch (b) {
            case 0:
                zi3Var.p(true, false);
                break;
            case 1:
                yl5 yl5Var = zi3Var.K;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                zi3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                zi3Var.c();
                break;
        }
    }
}
