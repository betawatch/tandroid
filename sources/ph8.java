// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph8 implements vd, bk, qf9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ ph8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 1:
                wh8Var.k0(i, z);
                break;
            default:
                wh8Var.k0(i, z);
                break;
        }
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        wh8 wh8Var = this.b;
        if (wh8Var.Z) {
            wh8Var.g0(view, wh8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof qg8)) {
            return false;
        }
        fh9 fh9Var = wh8Var.W;
        boolean z = !((qg8) view).c();
        wh8Var.Y = z;
        fh9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        wh8 wh8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (wh8Var = this.b).n0) != null && o8Var.isShowing()) {
            wh8Var.n0.d(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        wh8 wh8Var = this.b;
        vh8 vh8Var = wh8Var.u0;
        if (vh8Var != null) {
            vh8Var.d();
        } else {
            wh8Var.d0();
        }
    }
}
