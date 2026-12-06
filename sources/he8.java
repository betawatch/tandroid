// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class he8 implements kx4, m8, vj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le8 b;

    public /* synthetic */ he8(le8 le8Var, byte b) {
        this.a = b;
        this.b = le8Var;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        le8 le8Var = this.b;
        switch (b) {
            case 3:
                le8Var.a0(le8Var.b, le8Var.c, z, i);
                le8Var.finishFragment();
                break;
            default:
                le8Var.a0(le8Var.b, le8Var.c, z, i);
                le8Var.finishFragment();
                break;
        }
    }

    @Override // kx4
    public final boolean d(ct6 ct6Var) {
        byte b = this.a;
        le8 le8Var = this.b;
        switch (b) {
        }
        return le8Var.b.containsValue(ct6Var);
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        le8 le8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (le8Var = this.b).L) != null && o8Var.isShowing()) {
            le8Var.L.d(true);
        }
    }
}
