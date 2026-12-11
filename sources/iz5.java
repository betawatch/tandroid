// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz5 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz5 b;

    public /* synthetic */ iz5(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        nz5 nz5Var;
        nz5 nz5Var2;
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nz5Var = uz5Var.m) != null && nz5Var.isShowing()) {
                    uz5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nz5Var2 = uz5Var.m) != null && nz5Var2.isShowing()) {
                    uz5Var.v();
                    break;
                }
                break;
        }
    }
}
