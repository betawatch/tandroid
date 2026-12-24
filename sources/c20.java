// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c20 implements o7, rh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ c20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        if (!(view instanceof q30)) {
            return false;
        }
        p30 p30Var = this.b;
        if (p30Var.E0()) {
            return false;
        }
        q30 q30Var = (q30) view;
        p30Var.N0(q30Var, q30Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void k(int i) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = p30.P2;
                    if (i < 6) {
                        MediaController.y().k0(true, fArr[i]);
                        p30Var.R0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = hqa.L0;
                    if ((z && i == 1) || (hqa.K0 && i == 2)) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(i);
                    }
                    p30Var.p1.f();
                    if (z != hqa.L0) {
                        p30Var.n1.I0();
                        p30Var.I0(false);
                    }
                } else if (i == 4) {
                    if (hqa.P0 == 1) {
                        hqa.F(0);
                    } else {
                        hqa.F(1);
                    }
                } else if (hqa.P0 == 2) {
                    hqa.F(0);
                } else {
                    hqa.F(2);
                }
                p30Var.T0();
                break;
            default:
                p30Var.F0(i);
                break;
        }
    }
}
