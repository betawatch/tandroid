// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f10 implements m7, kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;

    public /* synthetic */ f10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override // kb9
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
    public final void k(int i) {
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
                    boolean z = wja.K0;
                    if ((z && i == 1) || (wja.J0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    s20Var.p1.f();
                    if (z != wja.K0) {
                        s20Var.n1.G0();
                        s20Var.H0(false);
                    }
                } else if (i == 4) {
                    if (wja.O0 == 1) {
                        wja.D(0);
                    } else {
                        wja.D(1);
                    }
                } else if (wja.O0 == 2) {
                    wja.D(0);
                } else {
                    wja.D(2);
                }
                s20Var.S0();
                break;
            default:
                s20Var.E0(i);
                break;
        }
    }
}
