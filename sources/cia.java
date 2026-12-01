// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cia implements g15, uv7, k8, h15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ija b;

    public /* synthetic */ cia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override // h15
    public final int g() {
        return ctb.v0(ctb.d6, this.b.H0);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = ijaVar.A2) != null && m8Var.isShowing()) {
                    ijaVar.A2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = ijaVar.A2) != null && m8Var2.isShowing()) {
                    ijaVar.A2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // g15
    public final void o(int i) {
        ija ijaVar = this.b;
        bs3 bs3Var = ijaVar.F2;
        if (Build.VERSION.SDK_INT < 31 || bs3Var == null) {
            return;
        }
        if (azd.a(i, 4)) {
            bs3Var.h(ijaVar.V0.e());
        }
        bs3Var.e(ijaVar.K2, ijaVar.b.getWidth(), ijaVar.b.getHeight());
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        WindowInsets g = e8dVar.g();
        ija ijaVar = this.b;
        ijaVar.m0(g);
        lt5 f = e8dVar.a.f(519);
        if (!ijaVar.x2.equals(f)) {
            ijaVar.x2 = f;
            ijaVar.c.requestLayout();
        }
        return e8d.b;
    }
}
