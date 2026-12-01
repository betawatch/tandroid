// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh3 b;

    public /* synthetic */ jh3(uh3 uh3Var, byte b) {
        this.a = b;
        this.b = uh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uh3 uh3Var = this.b;
        switch (b) {
            case 0:
                uh3Var.p(true, false);
                break;
            case 1:
                kj5 kj5Var = uh3Var.K;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                uh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                uh3Var.c();
                break;
        }
    }
}
