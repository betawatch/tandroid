// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g06 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s06 b;

    public /* synthetic */ g06(s06 s06Var, byte b) {
        this.a = b;
        this.b = s06Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        l06 l06Var;
        l06 l06Var2;
        byte b = this.a;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (l06Var = s06Var.m) != null && l06Var.isShowing()) {
                    s06Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (l06Var2 = s06Var.m) != null && l06Var2.isShowing()) {
                    s06Var.v();
                    break;
                }
                break;
        }
    }
}
