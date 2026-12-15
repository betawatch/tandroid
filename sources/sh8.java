// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh8 implements vd, bk, tf9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh8 b;

    public /* synthetic */ sh8(zh8 zh8Var, byte b) {
        this.a = b;
        this.b = zh8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        zh8 zh8Var = this.b;
        switch (b) {
            case 1:
                zh8Var.k0(i, z);
                break;
            default:
                zh8Var.k0(i, z);
                break;
        }
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        zh8 zh8Var = this.b;
        if (zh8Var.Z) {
            zh8Var.g0(view, zh8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof tg8)) {
            return false;
        }
        ih9 ih9Var = zh8Var.W;
        boolean z = !((tg8) view).c();
        zh8Var.Y = z;
        ih9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        zh8 zh8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (zh8Var = this.b).n0) != null && o8Var.isShowing()) {
            zh8Var.n0.d(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        zh8 zh8Var = this.b;
        yh8 yh8Var = zh8Var.u0;
        if (yh8Var != null) {
            yh8Var.d();
        } else {
            zh8Var.d0();
        }
    }
}
