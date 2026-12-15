// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e06 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q06 b;

    public /* synthetic */ e06(q06 q06Var, byte b) {
        this.a = b;
        this.b = q06Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        j06 j06Var;
        j06 j06Var2;
        byte b = this.a;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (j06Var = q06Var.m) != null && j06Var.isShowing()) {
                    q06Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (j06Var2 = q06Var.m) != null && j06Var2.isShowing()) {
                    q06Var.v();
                    break;
                }
                break;
        }
    }
}
