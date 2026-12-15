// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb6 implements m8, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb6 b;

    public /* synthetic */ qb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            xb6 xb6Var = this.b;
            if (xb6Var.s.isShowing()) {
                xb6Var.s.d(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 1:
                wb6 wb6Var = xb6Var.r;
                if (wb6Var != null) {
                    wb6Var.e();
                    break;
                }
                break;
            default:
                wb6 wb6Var2 = xb6Var.r;
                if (wb6Var2 != null) {
                    wb6Var2.h();
                    break;
                }
                break;
        }
    }
}
