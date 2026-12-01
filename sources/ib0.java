// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb0 b;

    public /* synthetic */ ib0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                if (!yb0Var.V) {
                    if (yb0Var.O <= 0.0f) {
                        yb0Var.k0(!yb0Var.a.w, true, false);
                        break;
                    } else {
                        if (yb0Var.N != null) {
                            yb0Var.F = 1.0f;
                            yb0Var.G = true;
                        }
                        gl.u1(yb0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                yb0Var.getClass();
                yb0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
