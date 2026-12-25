// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo4 implements jn9, kn9 {
    public final /* synthetic */ ap4 a;

    public /* synthetic */ oo4(ap4 ap4Var) {
        this.a = ap4Var;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        ap4 ap4Var = this.a;
        if (!ap4Var.N.b() || ap4Var.n || !ap4Var.N.f((xo4) view)) {
            return false;
        }
        ap4Var.J.j1(true);
        return true;
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        uo4 uo4Var;
        ap4 ap4Var = this.a;
        if (ap4Var.N.b()) {
            xo4 xo4Var = (xo4) view;
            if (!ap4Var.n) {
                if (i != ap4Var.O || (uo4Var = ap4Var.N) == null) {
                    ap4Var.i(xo4Var.b, i);
                    return;
                } else {
                    uo4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = cn.M(6.0f);
                RectF rectF = xo4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                ap4Var.N.i(xo4Var.b.a);
            }
        }
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
