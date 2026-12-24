// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai8 implements ky4, m8, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei8 b;

    public /* synthetic */ ai8(ei8 ei8Var, byte b) {
        this.a = b;
        this.b = ei8Var;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        ei8 ei8Var = this.b;
        switch (b) {
            case 3:
                ei8Var.a0(ei8Var.b, ei8Var.c, z, i);
                ei8Var.finishFragment();
                break;
            default:
                ei8Var.a0(ei8Var.b, ei8Var.c, z, i);
                ei8Var.finishFragment();
                break;
        }
    }

    @Override // ky4
    public final boolean f(xv6 xv6Var) {
        byte b = this.a;
        ei8 ei8Var = this.b;
        switch (b) {
        }
        return ei8Var.b.containsValue(xv6Var);
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        ei8 ei8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ei8Var = this.b).L) != null && o8Var.isShowing()) {
            ei8Var.L.d(true);
        }
    }
}
