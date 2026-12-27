// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k66 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w66 b;

    public /* synthetic */ k66(w66 w66Var, byte b) {
        this.a = b;
        this.b = w66Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        p66 p66Var;
        p66 p66Var2;
        byte b = this.a;
        w66 w66Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (p66Var = w66Var.m) != null && p66Var.isShowing()) {
                    w66Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (p66Var2 = w66Var.m) != null && p66Var2.isShowing()) {
                    w66Var.v();
                    break;
                }
                break;
        }
    }
}
