// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                ek5 ek5Var = ni3Var.K;
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                ni3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                ni3Var.c();
                break;
        }
    }
}
