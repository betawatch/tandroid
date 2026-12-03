// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc8 implements uw4, k8, oj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc8 b;

    public /* synthetic */ rc8(vc8 vc8Var, byte b) {
        this.a = b;
        this.b = vc8Var;
    }

    @Override // uw4
    public final boolean c(ks6 ks6Var) {
        byte b = this.a;
        vc8 vc8Var = this.b;
        switch (b) {
        }
        return vc8Var.b.containsValue(ks6Var);
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        vc8 vc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (vc8Var = this.b).L) != null && m8Var.isShowing()) {
            vc8Var.L.d(true);
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        vc8 vc8Var = this.b;
        switch (b) {
            case 3:
                vc8Var.a0(vc8Var.b, vc8Var.c, z, i);
                vc8Var.finishFragment();
                break;
            default:
                vc8Var.a0(vc8Var.b, vc8Var.c, z, i);
                vc8Var.finishFragment();
                break;
        }
    }
}
