// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc0 b;

    public /* synthetic */ hc0(xc0 xc0Var, byte b) {
        this.a = b;
        this.b = xc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc0 xc0Var = this.b;
        switch (b) {
            case 0:
                if (!xc0Var.T) {
                    if (xc0Var.N <= 0.0f) {
                        xc0Var.o0(!xc0Var.a.w, true, false);
                        break;
                    } else {
                        if (xc0Var.M != null) {
                            xc0Var.F = 1.0f;
                            xc0Var.G = true;
                        }
                        bm.w1(xc0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                xc0Var.getClass();
                xc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
