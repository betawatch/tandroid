// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz5 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;

    public /* synthetic */ kz5(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        pz5 pz5Var;
        pz5 pz5Var2;
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (pz5Var = wz5Var.m) != null && pz5Var.isShowing()) {
                    wz5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (pz5Var2 = wz5Var.m) != null && pz5Var2.isShowing()) {
                    wz5Var.v();
                    break;
                }
                break;
        }
    }
}
