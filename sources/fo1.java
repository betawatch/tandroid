// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ fo1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        a87 a87Var;
        a87 a87Var2;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                return ov1Var.L9();
            case 1:
                ov1 ov1Var2 = this.b;
                byte b2 = ov1Var2.hc;
                if (b2 == 1 && (a87Var2 = ov1Var2.H5) != null) {
                    ov1Var2.J(a87Var2.e1(), 0, 0, 0, true, true);
                    return true;
                }
                if (ov1Var2.x5 == null || b2 != 2 || (a87Var = ov1Var2.F5) == null) {
                    return false;
                }
                ov1Var2.J(a87Var.e1(), 0, 0, 0, true, true);
                return true;
            default:
                a87 a87Var3 = ov1Var.v5;
                if (a87Var3 == null) {
                    return false;
                }
                if (!gl.g(a87Var3.T0)) {
                    return true;
                }
                new p31(a21.a(ov1Var.getParentActivity()), ov1Var.Da).k(false).j();
                return true;
        }
    }
}
