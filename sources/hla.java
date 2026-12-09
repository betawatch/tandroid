// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hla implements u35, gz7, m8, v35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ hla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        WindowInsets g = sbdVar.g();
        nma nmaVar = this.b;
        nmaVar.m0(g);
        yv5 f = sbdVar.a.f(519);
        if (!nmaVar.x2.equals(f)) {
            nmaVar.x2 = f;
            nmaVar.c.requestLayout();
        }
        return sbd.b;
    }

    @Override // v35
    public final int g() {
        return nwb.w0(nwb.d6, this.b.H0);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = nmaVar.A2) != null && o8Var.isShowing()) {
                    nmaVar.A2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = nmaVar.A2) != null && o8Var2.isShowing()) {
                    nmaVar.A2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // u35
    public final void p(int i) {
        nma nmaVar = this.b;
        et3 et3Var = nmaVar.F2;
        if (Build.VERSION.SDK_INT < 31 || et3Var == null) {
            return;
        }
        if (o2e.a(i, 4)) {
            et3Var.h(nmaVar.V0.e());
        }
        et3Var.e(nmaVar.K2, nmaVar.b.getWidth(), nmaVar.b.getHeight());
    }
}
