// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj3 b;

    public /* synthetic */ aj3(lj3 lj3Var, byte b) {
        this.a = b;
        this.b = lj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj3 lj3Var = this.b;
        switch (b) {
            case 0:
                lj3Var.p(true, false);
                break;
            case 1:
                xm5 xm5Var = lj3Var.K;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                lj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                lj3Var.c();
                break;
        }
    }
}
