// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f10 implements m7, jb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;

    public /* synthetic */ f10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        if (!(view instanceof t20)) {
            return false;
        }
        s20 s20Var = this.b;
        if (s20Var.D0()) {
            return false;
        }
        t20 t20Var = (t20) view;
        s20Var.M0(t20Var, t20Var.getMessageObject());
        return true;
    }

    @Override // m7
    public final void m(int i) {
        byte b = this.a;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = s20.P2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        s20Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = vja.K0;
                    if ((z && i == 1) || (vja.J0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    s20Var.p1.f();
                    if (z != vja.K0) {
                        s20Var.n1.G0();
                        s20Var.H0(false);
                    }
                } else if (i == 4) {
                    if (vja.O0 == 1) {
                        vja.D(0);
                    } else {
                        vja.D(1);
                    }
                } else if (vja.O0 == 2) {
                    vja.D(0);
                } else {
                    vja.D(2);
                }
                s20Var.S0();
                break;
            default:
                s20Var.E0(i);
                break;
        }
    }
}
