// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c20 implements o7, wf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ c20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // wf9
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
                    boolean z = joa.K0;
                    if ((z && i == 1) || (joa.J0 && i == 2)) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(i);
                    }
                    p30Var.p1.f();
                    if (z != joa.K0) {
                        p30Var.n1.H0();
                        p30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (joa.O0 == 1) {
                        joa.D(0);
                    } else {
                        joa.D(1);
                    }
                } else if (joa.O0 == 2) {
                    joa.D(0);
                } else {
                    joa.D(2);
                }
                p30Var.S0();
                break;
            default:
                p30Var.E0(i);
                break;
        }
    }
}
