// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th8 implements vd, bk, uf9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai8 b;

    public /* synthetic */ th8(ai8 ai8Var, byte b) {
        this.a = b;
        this.b = ai8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        ai8 ai8Var = this.b;
        switch (b) {
            case 1:
                ai8Var.k0(i, z);
                break;
            default:
                ai8Var.k0(i, z);
                break;
        }
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        ai8 ai8Var = this.b;
        if (ai8Var.Z) {
            ai8Var.g0(view, ai8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof ug8)) {
            return false;
        }
        jh9 jh9Var = ai8Var.W;
        boolean z = !((ug8) view).c();
        ai8Var.Y = z;
        jh9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ai8 ai8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ai8Var = this.b).n0) != null && o8Var.isShowing()) {
            ai8Var.n0.d(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ai8 ai8Var = this.b;
        zh8 zh8Var = ai8Var.u0;
        if (zh8Var != null) {
            zh8Var.d();
        } else {
            ai8Var.d0();
        }
    }
}
