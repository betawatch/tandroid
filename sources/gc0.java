// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                if (!wc0Var.V) {
                    if (wc0Var.O <= 0.0f) {
                        wc0Var.l0(!wc0Var.a.w, true, false);
                        break;
                    } else {
                        if (wc0Var.N != null) {
                            wc0Var.F = 1.0f;
                            wc0Var.G = true;
                        }
                        bm.w1(wc0Var.fragmentView);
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
