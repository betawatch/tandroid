// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                um5 um5Var = lj3Var.K;
                if (um5Var != null) {
                    um5Var.f(true);
                }
                lj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                lj3Var.c();
                break;
        }
    }
}
