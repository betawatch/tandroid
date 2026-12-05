// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay5 implements l8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny5 b;

    public /* synthetic */ ay5(ny5 ny5Var, byte b) {
        this.a = b;
        this.b = ny5Var;
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        gy5 gy5Var;
        gy5 gy5Var2;
        byte b = this.a;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (gy5Var = ny5Var.m) != null && gy5Var.isShowing()) {
                    ny5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (gy5Var2 = ny5Var.m) != null && gy5Var2.isShowing()) {
                    ny5Var.v();
                    break;
                }
                break;
        }
    }
}
