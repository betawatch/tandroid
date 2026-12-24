// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii6 implements m8, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ ii6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            pi6 pi6Var = this.b;
            if (pi6Var.s.isShowing()) {
                pi6Var.s.d(true);
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 1:
                oi6 oi6Var = pi6Var.r;
                if (oi6Var != null) {
                    oi6Var.d();
                    break;
                }
                break;
            default:
                oi6 oi6Var2 = pi6Var.r;
                if (oi6Var2 != null) {
                    oi6Var2.f();
                    break;
                }
                break;
        }
    }
}
