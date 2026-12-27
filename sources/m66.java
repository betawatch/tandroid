// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m66 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;

    public /* synthetic */ m66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        r66 r66Var;
        r66 r66Var2;
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r66Var = y66Var.m) != null && r66Var.isShowing()) {
                    y66Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r66Var2 = y66Var.m) != null && r66Var2.isShowing()) {
                    y66Var.v();
                    break;
                }
                break;
        }
    }
}
