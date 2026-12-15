// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j06 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v06 b;

    public /* synthetic */ j06(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o06 o06Var;
        o06 o06Var2;
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o06Var = v06Var.m) != null && o06Var.isShowing()) {
                    v06Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o06Var2 = v06Var.m) != null && o06Var2.isShowing()) {
                    v06Var.v();
                    break;
                }
                break;
        }
    }
}
