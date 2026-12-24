// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ooa implements t45, l18, m8, u45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpa b;

    public /* synthetic */ ooa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        WindowInsets g = bhdVar.g();
        tpa tpaVar = this.b;
        tpaVar.m0(g);
        hx5 f = bhdVar.a.f(519);
        if (!tpaVar.x2.equals(f)) {
            tpaVar.x2 = f;
            tpaVar.c.requestLayout();
        }
        return bhd.b;
    }

    @Override // u45
    public final int i() {
        return p0c.u0(p0c.X5, this.b.H0);
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = tpaVar.A2) != null && o8Var.isShowing()) {
                    tpaVar.A2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = tpaVar.A2) != null && o8Var2.isShowing()) {
                    tpaVar.A2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // t45
    public final void o(int i) {
        tpa tpaVar = this.b;
        wt3 wt3Var = tpaVar.F2;
        if (Build.VERSION.SDK_INT < 31 || wt3Var == null) {
            return;
        }
        if (q7e.a(i, 4)) {
            wt3Var.h(tpaVar.V0.e());
        }
        wt3Var.e(tpaVar.K2, tpaVar.b.getWidth(), tpaVar.b.getHeight());
    }
}
