// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
