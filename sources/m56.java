// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m56 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;

    public /* synthetic */ m56(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        r56 r56Var;
        r56 r56Var2;
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r56Var = y56Var.m) != null && r56Var.isShowing()) {
                    y56Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r56Var2 = y56Var.m) != null && r56Var2.isShowing()) {
                    y56Var.v();
                    break;
                }
                break;
        }
    }
}
