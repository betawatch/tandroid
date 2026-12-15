// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nma implements h45, vz7, m8, i45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tna b;

    public /* synthetic */ nma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override // i45
    public final int h() {
        return cyb.u0(cyb.X5, this.b.H0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = tnaVar.A2) != null && o8Var.isShowing()) {
                    tnaVar.A2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = tnaVar.A2) != null && o8Var2.isShowing()) {
                    tnaVar.A2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // h45
    public final void q(int i) {
        tna tnaVar = this.b;
        st3 st3Var = tnaVar.F2;
        if (Build.VERSION.SDK_INT < 31 || st3Var == null) {
            return;
        }
        if (j4e.a(i, 4)) {
            st3Var.h(tnaVar.V0.e());
        }
        st3Var.e(tnaVar.K2, tnaVar.b.getWidth(), tnaVar.b.getHeight());
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        WindowInsets g = nddVar.g();
        tna tnaVar = this.b;
        tnaVar.m0(g);
        uw5 f = nddVar.a.f(519);
        if (!tnaVar.x2.equals(f)) {
            tnaVar.x2 = f;
            tnaVar.c.requestLayout();
        }
        return ndd.b;
    }
}
