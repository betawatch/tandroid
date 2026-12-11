// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi3 b;

    public /* synthetic */ ni3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                yi3Var.p(true, false);
                break;
            case 1:
                xl5 xl5Var = yi3Var.K;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                yi3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                yi3Var.c();
                break;
        }
    }
}
