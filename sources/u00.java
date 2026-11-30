// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u00 implements m7, ha9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;

    public /* synthetic */ u00(i20 i20Var, byte b) {
        this.a = b;
        this.b = i20Var;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        if (!(view instanceof j20)) {
            return false;
        }
        i20 i20Var = this.b;
        if (i20Var.J0()) {
            return false;
        }
        j20 j20Var = (j20) view;
        i20Var.S0(j20Var, j20Var.getMessageObject());
        return true;
    }

    @Override // m7
    public final void m(int i) {
        byte b = this.a;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = i20.T2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        i20Var.W0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = qia.K0;
                    if ((z && i == 1) || (qia.J0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    i20Var.t1.f();
                    if (z != qia.K0) {
                        i20Var.r1.F0();
                        i20Var.N0(false);
                    }
                } else if (i == 4) {
                    if (qia.O0 == 1) {
                        qia.D(0);
                    } else {
                        qia.D(1);
                    }
                } else if (qia.O0 == 2) {
                    qia.D(0);
                } else {
                    qia.D(2);
                }
                i20Var.Y0();
                break;
            default:
                i20Var.K0(i);
                break;
        }
    }
}
