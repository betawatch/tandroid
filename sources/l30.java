// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l30 implements o7, fn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;

    public /* synthetic */ l30(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        if (!(view instanceof z40)) {
            return false;
        }
        y40 y40Var = this.b;
        if (y40Var.E0()) {
            return false;
        }
        z40 z40Var = (z40) view;
        y40Var.N0(z40Var, z40Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void l(int i) {
        byte b = this.a;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = y40.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        y40Var.R0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = pwa.K0;
                    if ((z && i == 1) || (pwa.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    y40Var.s1.f();
                    if (z != pwa.K0) {
                        y40Var.q1.I0();
                        y40Var.I0(false);
                    }
                } else if (i == 4) {
                    if (pwa.O0 == 1) {
                        pwa.F(0);
                    } else {
                        pwa.F(1);
                    }
                } else if (pwa.O0 == 2) {
                    pwa.F(0);
                } else {
                    pwa.F(2);
                }
                y40Var.T0();
                break;
            default:
                y40Var.F0(i);
                break;
        }
    }
}
