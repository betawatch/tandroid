// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c20 implements o7, qf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ c20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        if (!(view instanceof q30)) {
            return false;
        }
        p30 p30Var = this.b;
        if (p30Var.D0()) {
            return false;
        }
        q30 q30Var = (q30) view;
        p30Var.M0(q30Var, q30Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void l(int i) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = p30.P2;
                    if (i < 6) {
                        MediaController.y().k0(true, fArr[i]);
                        p30Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = doa.K0;
                    if ((z && i == 1) || (doa.J0 && i == 2)) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(i);
                    }
                    p30Var.p1.f();
                    if (z != doa.K0) {
                        p30Var.n1.H0();
                        p30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (doa.O0 == 1) {
                        doa.D(0);
                    } else {
                        doa.D(1);
                    }
                } else if (doa.O0 == 2) {
                    doa.D(0);
                } else {
                    doa.D(2);
                }
                p30Var.S0();
                break;
            default:
                p30Var.E0(i);
                break;
        }
    }
}
