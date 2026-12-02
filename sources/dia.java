// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements f15, vv7, k8, g15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jja b;

    public /* synthetic */ dia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override // g15
    public final int g() {
        return etb.v0(etb.d6, this.b.H0);
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = jjaVar.A2) != null && m8Var.isShowing()) {
                    jjaVar.A2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = jjaVar.A2) != null && m8Var2.isShowing()) {
                    jjaVar.A2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // f15
    public final void o(int i) {
        jja jjaVar = this.b;
        as3 as3Var = jjaVar.F2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (bzd.a(i, 4)) {
            as3Var.h(jjaVar.V0.e());
        }
        as3Var.e(jjaVar.K2, jjaVar.b.getWidth(), jjaVar.b.getHeight());
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        WindowInsets g = f8dVar.g();
        jja jjaVar = this.b;
        jjaVar.m0(g);
        kt5 f = f8dVar.a.f(519);
        if (!jjaVar.x2.equals(f)) {
            jjaVar.x2 = f;
            jjaVar.c.requestLayout();
        }
        return f8d.b;
    }
}
