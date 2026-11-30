// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg3 b;

    public /* synthetic */ ng3(yg3 yg3Var, byte b) {
        this.a = b;
        this.b = yg3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yg3 yg3Var = this.b;
        switch (b) {
            case 0:
                yg3Var.p(true, false);
                break;
            case 1:
                jh5 jh5Var = yg3Var.K;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                yg3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                yg3Var.c();
                break;
        }
    }
}
