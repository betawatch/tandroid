// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                        yb0Var.l0(!yb0Var.a.w, true, false);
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
