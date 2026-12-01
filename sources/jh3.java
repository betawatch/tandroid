// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                lj5 lj5Var = uh3Var.K;
                if (lj5Var != null) {
                    lj5Var.f(true);
                }
                uh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                uh3Var.c();
                break;
        }
    }
}
