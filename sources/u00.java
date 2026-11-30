// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u00 implements m7, b99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;

    public /* synthetic */ u00(i20 i20Var, byte b) {
        this.a = b;
        this.b = i20Var;
    }

    @Override // b99
    public final boolean e(int i, View view) {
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
    public final void g(int i) {
        byte b = this.a;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = i20.T2;
                    if (i < 6) {
                        MediaController.z().p0(true, fArr[i]);
                        i20Var.W0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = kha.K0;
                    if ((z && i == 1) || (kha.J0 && i == 2)) {
                        MediaController.z().o0(0);
                    } else {
                        MediaController.z().o0(i);
                    }
                    i20Var.t1.f();
                    if (z != kha.K0) {
                        i20Var.r1.F0();
                        i20Var.N0(false);
                    }
                } else if (i == 4) {
                    if (kha.O0 == 1) {
                        kha.D(0);
                    } else {
                        kha.D(1);
                    }
                } else if (kha.O0 == 2) {
                    kha.D(0);
                } else {
                    kha.D(2);
                }
                i20Var.Y0();
                break;
            default:
                i20Var.K0(i);
                break;
        }
    }
}
