// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class km3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm3 b;

    public /* synthetic */ km3(wm3 wm3Var, byte b) {
        this.a = b;
        this.b = wm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wm3 wm3Var = this.b;
        switch (b) {
            case 0:
                wm3Var.p(true, false);
                break;
            case 1:
                ls5 ls5Var = wm3Var.N;
                if (ls5Var != null) {
                    ls5Var.f(true);
                }
                wm3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                wm3Var.c();
                break;
        }
    }
}
