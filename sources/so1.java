// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ so1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ca7 ca7Var;
        ca7 ca7Var2;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                return hw1Var.N9();
            case 1:
                hw1 hw1Var2 = this.b;
                byte b2 = hw1Var2.qc;
                if (b2 == 1 && (ca7Var2 = hw1Var2.H5) != null) {
                    hw1Var2.k(ca7Var2.f1(), 0, true, 0, true, 0);
                    return true;
                }
                if (hw1Var2.x5 == null || b2 != 2 || (ca7Var = hw1Var2.F5) == null) {
                    return false;
                }
                hw1Var2.k(ca7Var.f1(), 0, true, 0, true, 0);
                return true;
            default:
                ca7 ca7Var3 = hw1Var.v5;
                if (ca7Var3 == null) {
                    return false;
                }
                if (!am.g(ca7Var3.T0)) {
                    return true;
                }
                new m41(x21.a(hw1Var.getParentActivity()), hw1Var.Ha).k(false).j();
                return true;
        }
    }
}
