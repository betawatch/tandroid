// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by5 b;

    public /* synthetic */ qx5(by5 by5Var, byte b) {
        this.a = b;
        this.b = by5Var;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        vx5 vx5Var;
        vx5 vx5Var2;
        byte b = this.a;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vx5Var = by5Var.m) != null && vx5Var.isShowing()) {
                    by5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vx5Var2 = by5Var.m) != null && vx5Var2.isShowing()) {
                    by5Var.v();
                    break;
                }
                break;
        }
    }
}
