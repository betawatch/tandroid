// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc8 implements bw4, k8, gj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc8 b;

    public /* synthetic */ cc8(gc8 gc8Var, byte b) {
        this.a = b;
        this.b = gc8Var;
    }

    @Override // bw4
    public final boolean c(rr6 rr6Var) {
        byte b = this.a;
        gc8 gc8Var = this.b;
        switch (b) {
        }
        return gc8Var.b.containsValue(rr6Var);
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        gc8 gc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (gc8Var = this.b).L) != null && m8Var.isShowing()) {
            gc8Var.L.d(true);
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        gc8 gc8Var = this.b;
        switch (b) {
            case 3:
                gc8Var.a0(gc8Var.b, gc8Var.c, z, i);
                gc8Var.finishFragment();
                break;
            default:
                gc8Var.a0(gc8Var.b, gc8Var.c, z, i);
                gc8Var.finishFragment();
                break;
        }
    }
}
