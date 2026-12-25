// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r66 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d76 b;

    public /* synthetic */ r66(d76 d76Var, byte b) {
        this.a = b;
        this.b = d76Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        w66 w66Var;
        w66 w66Var2;
        byte b = this.a;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (w66Var = d76Var.m) != null && w66Var.isShowing()) {
                    d76Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (w66Var2 = d76Var.m) != null && w66Var2.isShowing()) {
                    d76Var.v();
                    break;
                }
                break;
        }
    }
}
