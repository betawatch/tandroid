// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
