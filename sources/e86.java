// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e86 implements ed, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l86 b;

    public /* synthetic */ e86(l86 l86Var, byte b) {
        this.a = b;
        this.b = l86Var;
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            l86 l86Var = this.b;
            if (l86Var.s.isShowing()) {
                l86Var.s.d(true);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        l86 l86Var = this.b;
        switch (b) {
            case 0:
                k86 k86Var = l86Var.r;
                if (k86Var != null) {
                    k86Var.i();
                    break;
                }
                break;
            default:
                k86 k86Var2 = l86Var.r;
                if (k86Var2 != null) {
                    k86Var2.e();
                    break;
                }
                break;
        }
    }
}
