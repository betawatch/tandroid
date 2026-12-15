// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg8 implements gy4, m8, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg8 b;

    public /* synthetic */ lg8(pg8 pg8Var, byte b) {
        this.a = b;
        this.b = pg8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        pg8 pg8Var = this.b;
        switch (b) {
            case 3:
                pg8Var.b0(pg8Var.b, pg8Var.c, z, i);
                pg8Var.finishFragment();
                break;
            default:
                pg8Var.b0(pg8Var.b, pg8Var.c, z, i);
                pg8Var.finishFragment();
                break;
        }
    }

    @Override // gy4
    public final boolean d(wu6 wu6Var) {
        byte b = this.a;
        pg8 pg8Var = this.b;
        switch (b) {
        }
        return pg8Var.b.containsValue(wu6Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        pg8 pg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (pg8Var = this.b).L) != null && o8Var.isShowing()) {
            pg8Var.L.d(true);
        }
    }
}
