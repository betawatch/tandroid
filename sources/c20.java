// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c20 implements o7, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ c20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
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
    public final void j(int i) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = p30.P2;
                    if (i < 6) {
                        MediaController.y().l0(true, fArr[i]);
                        p30Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = uma.J0;
                    if ((z && i == 1) || (uma.I0 && i == 2)) {
                        MediaController.y().k0(0);
                    } else {
                        MediaController.y().k0(i);
                    }
                    p30Var.p1.f();
                    if (z != uma.J0) {
                        p30Var.n1.G0();
                        p30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (uma.N0 == 1) {
                        uma.D(0);
                    } else {
                        uma.D(1);
                    }
                } else if (uma.N0 == 2) {
                    uma.D(0);
                } else {
                    uma.D(2);
                }
                p30Var.S0();
                break;
            default:
                p30Var.E0(i);
                break;
        }
    }
}
