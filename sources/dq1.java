// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ dq1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        hh7 hh7Var;
        hh7 hh7Var2;
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                return qx1Var.X9();
            case 1:
                qx1 qx1Var2 = this.b;
                byte b2 = qx1Var2.wc;
                if (b2 == 1 && (hh7Var2 = qx1Var2.M5) != null) {
                    qx1Var2.l(hh7Var2.i1(), 0, true, 0, true, 0);
                    return true;
                }
                if (qx1Var2.C5 == null || b2 != 2 || (hh7Var = qx1Var2.K5) == null) {
                    return false;
                }
                qx1Var2.l(hh7Var.i1(), 0, true, 0, true, 0);
                return true;
            default:
                hh7 hh7Var3 = qx1Var.A5;
                if (hh7Var3 == null) {
                    return false;
                }
                if (!an.g(hh7Var3.T0)) {
                    return true;
                }
                new w51(i41.a(qx1Var.getParentActivity()), qx1Var.Na).k(false).j();
                return true;
        }
    }
}
