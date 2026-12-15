// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg8 implements ey4, m8, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng8 b;

    public /* synthetic */ jg8(ng8 ng8Var, byte b) {
        this.a = b;
        this.b = ng8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        ng8 ng8Var = this.b;
        switch (b) {
            case 3:
                ng8Var.b0(ng8Var.b, ng8Var.c, z, i);
                ng8Var.finishFragment();
                break;
            default:
                ng8Var.b0(ng8Var.b, ng8Var.c, z, i);
                ng8Var.finishFragment();
                break;
        }
    }

    @Override // ey4
    public final boolean d(uu6 uu6Var) {
        byte b = this.a;
        ng8 ng8Var = this.b;
        switch (b) {
        }
        return ng8Var.b.containsValue(uu6Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ng8 ng8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ng8Var = this.b).L) != null && o8Var.isShowing()) {
            ng8Var.L.d(true);
        }
    }
}
