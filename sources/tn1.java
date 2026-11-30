// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ tn1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        y57 y57Var;
        y57 y57Var2;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                return cv1Var.M9();
            case 1:
                cv1 cv1Var2 = this.b;
                byte b2 = cv1Var2.ec;
                if (b2 == 1 && (y57Var2 = cv1Var2.H5) != null) {
                    cv1Var2.I(y57Var2.e1(), 0, 0, 0, true, true);
                    return true;
                }
                if (cv1Var2.x5 == null || b2 != 2 || (y57Var = cv1Var2.F5) == null) {
                    return false;
                }
                cv1Var2.I(y57Var.e1(), 0, 0, 0, true, true);
                return true;
            default:
                y57 y57Var3 = cv1Var.v5;
                if (y57Var3 == null) {
                    return false;
                }
                if (!gl.g(y57Var3.T0)) {
                    return true;
                }
                new e31(p11.a(cv1Var.getParentActivity()), cv1Var.Ca).k(false).j();
                return true;
        }
    }
}
