// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m20 implements o7, rm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z30 b;

    public /* synthetic */ m20(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        if (!(view instanceof a40)) {
            return false;
        }
        z30 z30Var = this.b;
        if (z30Var.D0()) {
            return false;
        }
        a40 a40Var = (a40) view;
        z30Var.M0(a40Var, a40Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void g(int i) {
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = z30.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        z30Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = hwa.K0;
                    if ((z && i == 1) || (hwa.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    z30Var.s1.f();
                    if (z != hwa.K0) {
                        z30Var.q1.I0();
                        z30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (hwa.O0 == 1) {
                        hwa.D(0);
                    } else {
                        hwa.D(1);
                    }
                } else if (hwa.O0 == 2) {
                    hwa.D(0);
                } else {
                    hwa.D(2);
                }
                z30Var.S0();
                break;
            default:
                z30Var.E0(i);
                break;
        }
    }
}
