// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oua implements x85, i68, m8, y85 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tva b;

    public /* synthetic */ oua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        WindowInsets g = codVar.g();
        tva tvaVar = this.b;
        tvaVar.l0(g);
        u16 f = codVar.a.f(519);
        if (!tvaVar.A2.equals(f)) {
            tvaVar.A2 = f;
            tvaVar.c.requestLayout();
        }
        return cod.b;
    }

    @Override // y85
    public final int h() {
        return j6c.u0(j6c.X5, this.b.K0);
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = tvaVar.D2) != null && o8Var.isShowing()) {
                    tvaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = tvaVar.D2) != null && o8Var2.isShowing()) {
                    tvaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // x85
    public final void r(int i) {
        tva tvaVar = this.b;
        jw3 jw3Var = tvaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || jw3Var == null) {
            return;
        }
        if (dfe.a(i, 4)) {
            jw3Var.h(tvaVar.Y0.e());
        }
        jw3Var.e(tvaVar.N2, tvaVar.b.getWidth(), tvaVar.b.getHeight());
    }
}
