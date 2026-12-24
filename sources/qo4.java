// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo4 implements jo9, ko9 {
    public final /* synthetic */ bp4 a;

    public /* synthetic */ qo4(bp4 bp4Var) {
        this.a = bp4Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        bp4 bp4Var = this.a;
        if (!bp4Var.N.b() || bp4Var.n || !bp4Var.N.f((zo4) view)) {
            return false;
        }
        bp4Var.J.j1(true);
        return true;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        wo4 wo4Var;
        bp4 bp4Var = this.a;
        if (bp4Var.N.b()) {
            zo4 zo4Var = (zo4) view;
            if (!bp4Var.n) {
                if (i != bp4Var.O || (wo4Var = bp4Var.N) == null) {
                    bp4Var.i(zo4Var.b, i);
                    return;
                } else {
                    wo4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = cn.M(6.0f);
                RectF rectF = zo4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                bp4Var.N.i(zo4Var.b.a);
            }
        }
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
