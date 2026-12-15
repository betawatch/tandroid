// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class br1 extends o8 {
    public final /* synthetic */ jd9 p;
    public final /* synthetic */ gw1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br1(gw1 gw1Var, ug1 ug1Var, jd9 jd9Var) {
        super(ug1Var, -2, -2);
        this.q = gw1Var;
        this.p = jd9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        jd9 jd9Var = this.p;
        if (jd9Var != null) {
            jd9Var.a(z);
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
