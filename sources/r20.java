// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r20 implements o7, hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;

    public /* synthetic */ r20(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        if (!(view instanceof f40)) {
            return false;
        }
        e40 e40Var = this.b;
        if (e40Var.D0()) {
            return false;
        }
        f40 f40Var = (f40) view;
        e40Var.N0(f40Var, f40Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void l(int i) {
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = e40.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        e40Var.R0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = oia.K0;
                    if ((z && i == 1) || (oia.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    e40Var.s1.f();
                    if (z != oia.K0) {
                        e40Var.q1.I0();
                        e40Var.I0(false);
                    }
                } else if (i == 4) {
                    if (oia.O0 == 1) {
                        oia.F(0);
                    } else {
                        oia.F(1);
                    }
                } else if (oia.O0 == 2) {
                    oia.F(0);
                } else {
                    oia.F(2);
                }
                e40Var.T0();
                break;
            default:
                e40Var.E0(i);
                break;
        }
    }
}
