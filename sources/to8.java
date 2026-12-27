// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to8 implements ve, bl, fn9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp8 b;

    public /* synthetic */ to8(bp8 bp8Var, byte b) {
        this.a = b;
        this.b = bp8Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        bp8 bp8Var = this.b;
        switch (b) {
            case 1:
                bp8Var.r0(i, z);
                break;
            default:
                bp8Var.r0(i, z);
                break;
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        bp8 bp8Var = this.b;
        if (bp8Var.c0) {
            bp8Var.n0(view, bp8Var.N.e.get(i));
            return true;
        }
        if (!(view instanceof un8)) {
            return false;
        }
        uo9 uo9Var = bp8Var.Z;
        boolean z = !((un8) view).d();
        bp8Var.b0 = z;
        uo9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        bp8 bp8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (bp8Var = this.b).q0) != null && o8Var.isShowing()) {
            bp8Var.q0.d(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        bp8 bp8Var = this.b;
        ap8 ap8Var = bp8Var.x0;
        if (ap8Var != null) {
            ap8Var.a();
        } else {
            bp8Var.k0();
        }
    }
}
