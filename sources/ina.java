// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ina implements z55, t18, k8, a65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;

    public /* synthetic */ ina(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override // a65
    public final int k() {
        return yle.u0(yle.X5, this.b.K0);
    }

    @Override // z55
    public final void l(int i) {
        noa noaVar = this.b;
        ju3 ju3Var = noaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || ju3Var == null) {
            return;
        }
        if (uvg.a(i, 4)) {
            ju3Var.h(noaVar.Y0.e());
        }
        ju3Var.e(noaVar.N2, noaVar.b.getWidth(), noaVar.b.getHeight());
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = noaVar.D2) != null && m8Var.isShowing()) {
                    noaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = noaVar.D2) != null && m8Var2.isShowing()) {
                    noaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        WindowInsets g = b4gVar.g();
        noa noaVar = this.b;
        noaVar.n0(g);
        ex5 f = b4gVar.a.f(519);
        if (!noaVar.A2.equals(f)) {
            noaVar.A2 = f;
            noaVar.c.requestLayout();
        }
        return b4g.b;
    }
}
