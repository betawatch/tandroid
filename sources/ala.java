// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ala implements u35, ty7, m8, v35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gma b;

    public /* synthetic */ ala(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        WindowInsets g = kbdVar.g();
        gma gmaVar = this.b;
        gmaVar.m0(g);
        xv5 f = kbdVar.a.f(519);
        if (!gmaVar.x2.equals(f)) {
            gmaVar.x2 = f;
            gmaVar.c.requestLayout();
        }
        return kbd.b;
    }

    @Override // v35
    public final int f() {
        return jwb.w0(jwb.d6, this.b.H0);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = gmaVar.A2) != null && o8Var.isShowing()) {
                    gmaVar.A2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = gmaVar.A2) != null && o8Var2.isShowing()) {
                    gmaVar.A2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // u35
    public final void o(int i) {
        gma gmaVar = this.b;
        ct3 ct3Var = gmaVar.F2;
        if (Build.VERSION.SDK_INT < 31 || ct3Var == null) {
            return;
        }
        if (h2e.a(i, 4)) {
            ct3Var.h(gmaVar.V0.e());
        }
        ct3Var.e(gmaVar.K2, gmaVar.b.getWidth(), gmaVar.b.getHeight());
    }
}
