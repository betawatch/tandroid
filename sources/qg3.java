// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bh3 b;

    public /* synthetic */ qg3(bh3 bh3Var, byte b) {
        this.a = b;
        this.b = bh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bh3 bh3Var = this.b;
        switch (b) {
            case 0:
                bh3Var.p(true, false);
                break;
            case 1:
                ni5 ni5Var = bh3Var.K;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                bh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                bh3Var.c();
                break;
        }
    }
}
