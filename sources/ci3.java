// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni3 b;

    public /* synthetic */ ci3(ni3 ni3Var, byte b) {
        this.a = b;
        this.b = ni3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni3 ni3Var = this.b;
        switch (b) {
            case 0:
                ni3Var.p(true, false);
                break;
            case 1:
                ok5 ok5Var = ni3Var.K;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                ni3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                ni3Var.c();
                break;
        }
    }
}
