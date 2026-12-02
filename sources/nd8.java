// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd8 implements ed, gj, kb9, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud8 b;

    public /* synthetic */ nd8(ud8 ud8Var, byte b) {
        this.a = b;
        this.b = ud8Var;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        ud8 ud8Var = this.b;
        if (ud8Var.Z) {
            ud8Var.f0(view, ud8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof nc8)) {
            return false;
        }
        dd9 dd9Var = ud8Var.W;
        boolean z = !((nc8) view).b();
        ud8Var.Y = z;
        dd9Var.d(i, view, z);
        return false;
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        ud8 ud8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (ud8Var = this.b).n0) != null && m8Var.isShowing()) {
            ud8Var.n0.d(true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ud8 ud8Var = this.b;
        td8 td8Var = ud8Var.u0;
        if (td8Var != null) {
            td8Var.b();
        } else {
            ud8Var.c0();
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ud8 ud8Var = this.b;
        switch (b) {
            case 1:
                ud8Var.j0(i, z);
                break;
            default:
                ud8Var.j0(i, z);
                break;
        }
    }
}
