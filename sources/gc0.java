// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc0 b;

    public /* synthetic */ gc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                if (!wc0Var.T) {
                    if (wc0Var.N <= 0.0f) {
                        wc0Var.o0(!wc0Var.a.w, true, false);
                        break;
                    } else {
                        if (wc0Var.M != null) {
                            wc0Var.F = 1.0f;
                            wc0Var.G = true;
                        }
                        am.w1(wc0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                wc0Var.getClass();
                wc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
