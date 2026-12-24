// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj8 implements vd, bk, rh9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj8 b;

    public /* synthetic */ kj8(rj8 rj8Var, byte b) {
        this.a = b;
        this.b = rj8Var;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        rj8 rj8Var = this.b;
        switch (b) {
            case 1:
                rj8Var.j0(i, z);
                break;
            default:
                rj8Var.j0(i, z);
                break;
        }
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        rj8 rj8Var = this.b;
        if (rj8Var.Z) {
            rj8Var.f0(view, rj8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof li8)) {
            return false;
        }
        gj9 gj9Var = rj8Var.W;
        boolean z = !((li8) view).d();
        rj8Var.Y = z;
        gj9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        rj8 rj8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (rj8Var = this.b).n0) != null && o8Var.isShowing()) {
            rj8Var.n0.d(true);
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        rj8 rj8Var = this.b;
        qj8 qj8Var = rj8Var.u0;
        if (qj8Var != null) {
            qj8Var.d();
        } else {
            rj8Var.c0();
        }
    }
}
