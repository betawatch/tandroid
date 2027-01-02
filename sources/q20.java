// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q20 implements o7, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;

    public /* synthetic */ q20(d40 d40Var, byte b) {
        this.a = b;
        this.b = d40Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        if (!(view instanceof e40)) {
            return false;
        }
        d40 d40Var = this.b;
        if (d40Var.E0()) {
            return false;
        }
        e40 e40Var = (e40) view;
        d40Var.N0(e40Var, e40Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void o(int i) {
        byte b = this.a;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = d40.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        d40Var.R0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = yda.K0;
                    if ((z && i == 1) || (yda.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    d40Var.s1.f();
                    if (z != yda.K0) {
                        d40Var.q1.I0();
                        d40Var.I0(false);
                    }
                } else if (i == 4) {
                    if (yda.O0 == 1) {
                        yda.F(0);
                    } else {
                        yda.F(1);
                    }
                } else if (yda.O0 == 2) {
                    yda.F(0);
                } else {
                    yda.F(2);
                }
                d40Var.T0();
                break;
            default:
                d40Var.F0(i);
                break;
        }
    }
}
