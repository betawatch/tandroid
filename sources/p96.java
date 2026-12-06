// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p96 implements td, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w96 b;

    public /* synthetic */ p96(w96 w96Var, byte b) {
        this.a = b;
        this.b = w96Var;
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            w96 w96Var = this.b;
            if (w96Var.s.isShowing()) {
                w96Var.s.d(true);
            }
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        w96 w96Var = this.b;
        switch (b) {
            case 0:
                v96 v96Var = w96Var.r;
                if (v96Var != null) {
                    v96Var.h();
                    break;
                }
                break;
            default:
                v96 v96Var2 = w96Var.r;
                if (v96Var2 != null) {
                    v96Var2.e();
                    break;
                }
                break;
        }
    }
}
