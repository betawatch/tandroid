// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh3 b;

    public /* synthetic */ nh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 0:
                yh3Var.p(true, false);
                break;
            case 1:
                ei5 ei5Var = yh3Var.K;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                yh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                yh3Var.c();
                break;
        }
    }
}
