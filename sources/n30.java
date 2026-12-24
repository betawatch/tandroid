// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n30 implements o7, ko9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;

    public /* synthetic */ n30(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        if (!(view instanceof b50)) {
            return false;
        }
        a50 a50Var = this.b;
        if (a50Var.E0()) {
            return false;
        }
        b50 b50Var = (b50) view;
        a50Var.N0(b50Var, b50Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void h(int i) {
        byte b = this.a;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = a50.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        a50Var.R0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = yxa.K0;
                    if ((z && i == 1) || (yxa.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    a50Var.s1.f();
                    if (z != yxa.K0) {
                        a50Var.q1.I0();
                        a50Var.I0(false);
                    }
                } else if (i == 4) {
                    if (yxa.O0 == 1) {
                        yxa.F(0);
                    } else {
                        yxa.F(1);
                    }
                } else if (yxa.O0 == 2) {
                    yxa.F(0);
                } else {
                    yxa.F(2);
                }
                a50Var.T0();
                break;
            default:
                a50Var.F0(i);
                break;
        }
    }
}
