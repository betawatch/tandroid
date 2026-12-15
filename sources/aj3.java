// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                vm5 vm5Var = lj3Var.K;
                if (vm5Var != null) {
                    vm5Var.f(true);
                }
                lj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                lj3Var.c();
                break;
        }
    }
}
