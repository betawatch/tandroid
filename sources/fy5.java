// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy5 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy5 b;

    public /* synthetic */ fy5(sy5 sy5Var, byte b) {
        this.a = b;
        this.b = sy5Var;
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        ly5 ly5Var;
        ly5 ly5Var2;
        byte b = this.a;
        sy5 sy5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ly5Var = sy5Var.m) != null && ly5Var.isShowing()) {
                    sy5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ly5Var2 = sy5Var.m) != null && ly5Var2.isShowing()) {
                    sy5Var.v();
                    break;
                }
                break;
        }
    }
}
