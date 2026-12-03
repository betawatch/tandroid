// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi3 b;

    public /* synthetic */ di3(oi3 oi3Var, byte b) {
        this.a = b;
        this.b = oi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oi3 oi3Var = this.b;
        switch (b) {
            case 0:
                oi3Var.p(true, false);
                break;
            case 1:
                gk5 gk5Var = oi3Var.K;
                if (gk5Var != null) {
                    gk5Var.f(true);
                }
                oi3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                oi3Var.c();
                break;
        }
    }
}
