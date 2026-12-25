// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class n30 implements o7, kn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;

    public /* synthetic */ n30(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override // kn9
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
                    boolean z = xwa.K0;
                    if ((z && i == 1) || (xwa.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    a50Var.s1.f();
                    if (z != xwa.K0) {
                        a50Var.q1.I0();
                        a50Var.I0(false);
                    }
                } else if (i == 4) {
                    if (xwa.O0 == 1) {
                        xwa.F(0);
                    } else {
                        xwa.F(1);
                    }
                } else if (xwa.O0 == 2) {
                    xwa.F(0);
                } else {
                    xwa.F(2);
                }
                a50Var.T0();
                break;
            default:
                a50Var.F0(i);
                break;
        }
    }
}
