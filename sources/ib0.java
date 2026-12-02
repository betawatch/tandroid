// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
