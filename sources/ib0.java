// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
