// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d20 implements o7, xe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q30 b;

    public /* synthetic */ d20(q30 q30Var, byte b) {
        this.a = b;
        this.b = q30Var;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        if (!(view instanceof r30)) {
            return false;
        }
        q30 q30Var = this.b;
        if (q30Var.D0()) {
            return false;
        }
        r30 r30Var = (r30) view;
        q30Var.M0(r30Var, r30Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void k(int i) {
        byte b = this.a;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = q30.P2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        q30Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = bna.J0;
                    if ((z && i == 1) || (bna.I0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    q30Var.p1.f();
                    if (z != bna.J0) {
                        q30Var.n1.G0();
                        q30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (bna.N0 == 1) {
                        bna.D(0);
                    } else {
                        bna.D(1);
                    }
                } else if (bna.N0 == 2) {
                    bna.D(0);
                } else {
                    bna.D(2);
                }
                q30Var.S0();
                break;
            default:
                q30Var.E0(i);
                break;
        }
    }
}
