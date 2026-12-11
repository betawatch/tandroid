// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dr1 extends o8 {
    public final /* synthetic */ ec9 p;
    public final /* synthetic */ hw1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr1(hw1 hw1Var, qg1 qg1Var, ec9 ec9Var) {
        super(qg1Var, -2, -2);
        this.q = hw1Var;
        this.p = ec9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        ec9 ec9Var = this.p;
        if (ec9Var != null) {
            ec9Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        hw1 hw1Var = this.q;
        if (hw1Var.i9 == this) {
            e41 e41Var = e41.x;
            e41 e41Var2 = hw1Var.C1;
            if (e41Var == e41Var2 && e41Var2 != null) {
                e41Var2.b();
                hw1Var.C1 = null;
            }
            hw1Var.i9 = null;
            hw1Var.n9 = null;
            hw1Var.m9 = null;
            hw1Var.C0.R = true;
            if (hw1Var.j9) {
                hw1Var.z6(false, true, 0.0f);
            } else {
                hw1Var.j9 = true;
            }
            ws1 ws1Var = hw1Var.a0;
            if (ws1Var == null || ws1Var.getEditField() == null) {
                return;
            }
            hw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
