// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc8 implements cw4, k8, gj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc8 b;

    public /* synthetic */ bc8(fc8 fc8Var, byte b) {
        this.a = b;
        this.b = fc8Var;
    }

    @Override // cw4
    public final boolean c(sr6 sr6Var) {
        byte b = this.a;
        fc8 fc8Var = this.b;
        switch (b) {
        }
        return fc8Var.b.containsValue(sr6Var);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        fc8 fc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (fc8Var = this.b).L) != null && m8Var.isShowing()) {
            fc8Var.L.d(true);
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        fc8 fc8Var = this.b;
        switch (b) {
            case 3:
                fc8Var.Z(fc8Var.b, fc8Var.c, z, i);
                fc8Var.finishFragment();
                break;
            default:
                fc8Var.Z(fc8Var.b, fc8Var.c, z, i);
                fc8Var.finishFragment();
                break;
        }
    }
}
