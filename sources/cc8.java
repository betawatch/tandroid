// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
