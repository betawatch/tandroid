// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba8 implements fv4, k8, hk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa8 b;

    public /* synthetic */ ba8(fa8 fa8Var, byte b) {
        this.a = b;
        this.b = fa8Var;
    }

    @Override // fv4
    public final boolean a(lq6 lq6Var) {
        byte b = this.a;
        fa8 fa8Var = this.b;
        switch (b) {
        }
        return fa8Var.b.containsValue(lq6Var);
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        fa8 fa8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (fa8Var = this.b).L) != null && m8Var.isShowing()) {
            fa8Var.L.d(true);
        }
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        fa8 fa8Var = this.b;
        switch (b) {
            case 3:
                fa8Var.a0(fa8Var.b, fa8Var.c, z, i);
                fa8Var.finishFragment();
                break;
            default:
                fa8Var.a0(fa8Var.b, fa8Var.c, z, i);
                fa8Var.finishFragment();
                break;
        }
    }
}
