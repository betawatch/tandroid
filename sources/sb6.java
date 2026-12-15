// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb6 implements m8, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb6 b;

    public /* synthetic */ sb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            zb6 zb6Var = this.b;
            if (zb6Var.s.isShowing()) {
                zb6Var.s.d(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 1:
                yb6 yb6Var = zb6Var.r;
                if (yb6Var != null) {
                    yb6Var.e();
                    break;
                }
                break;
            default:
                yb6 yb6Var2 = zb6Var.r;
                if (yb6Var2 != null) {
                    yb6Var2.h();
                    break;
                }
                break;
        }
    }
}
