// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u10 implements m7, k99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i30 b;

    public /* synthetic */ u10(i30 i30Var, byte b) {
        this.a = b;
        this.b = i30Var;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        if (!(view instanceof j30)) {
            return false;
        }
        i30 i30Var = this.b;
        if (i30Var.J0()) {
            return false;
        }
        j30 j30Var = (j30) view;
        i30Var.S0(j30Var, j30Var.getMessageObject());
        return true;
    }

    @Override // m7
    public final void j(int i) {
        byte b = this.a;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = i30.T2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        i30Var.W0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = rha.K0;
                    if ((z && i == 1) || (rha.J0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    i30Var.t1.f();
                    if (z != rha.K0) {
                        i30Var.r1.E0();
                        i30Var.N0(false);
                    }
                } else if (i == 4) {
                    if (rha.O0 == 1) {
                        rha.D(0);
                    } else {
                        rha.D(1);
                    }
                } else if (rha.O0 == 2) {
                    rha.D(0);
                } else {
                    rha.D(2);
                }
                i30Var.Y0();
                break;
            default:
                i30Var.K0(i);
                break;
        }
    }
}
