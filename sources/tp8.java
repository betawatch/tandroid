// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp8 implements ve, bl, eo9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq8 b;

    public /* synthetic */ tp8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 1:
                bq8Var.r0(i, z);
                break;
            default:
                bq8Var.r0(i, z);
                break;
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        bq8 bq8Var = this.b;
        if (bq8Var.c0) {
            bq8Var.n0(view, bq8Var.N.e.get(i));
            return true;
        }
        if (!(view instanceof uo8)) {
            return false;
        }
        tp9 tp9Var = bq8Var.Z;
        boolean z = !((uo8) view).d();
        bq8Var.b0 = z;
        tp9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        bq8 bq8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (bq8Var = this.b).q0) != null && o8Var.isShowing()) {
            bq8Var.q0.d(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        bq8 bq8Var = this.b;
        aq8 aq8Var = bq8Var.x0;
        if (aq8Var != null) {
            aq8Var.a();
        } else {
            bq8Var.k0();
        }
    }
}
