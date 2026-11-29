// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw5 b;

    public /* synthetic */ qv5(bw5 bw5Var, byte b) {
        this.a = b;
        this.b = bw5Var;
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        vv5 vv5Var;
        vv5 vv5Var2;
        byte b = this.a;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vv5Var = bw5Var.m) != null && vv5Var.isShowing()) {
                    bw5Var.u();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vv5Var2 = bw5Var.m) != null && vv5Var2.isShowing()) {
                    bw5Var.u();
                    break;
                }
                break;
        }
    }
}
