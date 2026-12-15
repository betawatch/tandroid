// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class br1 extends o8 {
    public final /* synthetic */ kd9 p;
    public final /* synthetic */ gw1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br1(gw1 gw1Var, ug1 ug1Var, kd9 kd9Var) {
        super(ug1Var, -2, -2);
        this.q = gw1Var;
        this.p = kd9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        kd9 kd9Var = this.p;
        if (kd9Var != null) {
            kd9Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        gw1 gw1Var = this.q;
        if (gw1Var.i9 == this) {
            e41 e41Var = e41.x;
            e41 e41Var2 = gw1Var.C1;
            if (e41Var == e41Var2 && e41Var2 != null) {
                e41Var2.b();
                gw1Var.C1 = null;
            }
            gw1Var.i9 = null;
            gw1Var.n9 = null;
            gw1Var.m9 = null;
            gw1Var.C0.R = true;
            if (gw1Var.j9) {
                gw1Var.x6(false, true, 0.0f);
            } else {
                gw1Var.j9 = true;
            }
            ws1 ws1Var = gw1Var.a0;
            if (ws1Var == null || ws1Var.getEditField() == null) {
                return;
            }
            gw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
