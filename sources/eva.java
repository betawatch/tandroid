// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eva implements ea5, a78, m8, fa5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    public /* synthetic */ eva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override // fa5
    public final int i() {
        return d7c.u0(d7c.X5, this.b.K0);
    }

    @Override // ea5
    public final void l(int i) {
        jwa jwaVar = this.b;
        ox3 ox3Var = jwaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || ox3Var == null) {
            return;
        }
        if (pge.a(i, 4)) {
            ox3Var.h(jwaVar.Y0.e());
        }
        ox3Var.e(jwaVar.N2, jwaVar.b.getWidth(), jwaVar.b.getHeight());
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = jwaVar.D2) != null && o8Var.isShowing()) {
                    jwaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = jwaVar.D2) != null && o8Var2.isShowing()) {
                    jwaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        WindowInsets g = ipdVar.g();
        jwa jwaVar = this.b;
        jwaVar.m0(g);
        x26 f = ipdVar.a.f(519);
        if (!jwaVar.A2.equals(f)) {
            jwaVar.A2 = f;
            jwaVar.c.requestLayout();
        }
        return ipd.b;
    }
}
