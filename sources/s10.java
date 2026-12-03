// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s10 implements m7, bc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;

    public /* synthetic */ s10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        if (!(view instanceof g30)) {
            return false;
        }
        f30 f30Var = this.b;
        if (f30Var.D0()) {
            return false;
        }
        g30 g30Var = (g30) view;
        f30Var.M0(g30Var, g30Var.getMessageObject());
        return true;
    }

    @Override // m7
    public final void k(int i) {
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = f30.P2;
                    if (i < 6) {
                        MediaController.y().n0(true, fArr[i]);
                        f30Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = lka.J0;
                    if ((z && i == 1) || (lka.I0 && i == 2)) {
                        MediaController.y().m0(0);
                    } else {
                        MediaController.y().m0(i);
                    }
                    f30Var.p1.f();
                    if (z != lka.J0) {
                        f30Var.n1.G0();
                        f30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (lka.N0 == 1) {
                        lka.D(0);
                    } else {
                        lka.D(1);
                    }
                } else if (lka.N0 == 2) {
                    lka.D(0);
                } else {
                    lka.D(2);
                }
                f30Var.S0();
                break;
            default:
                f30Var.E0(i);
                break;
        }
    }
}
