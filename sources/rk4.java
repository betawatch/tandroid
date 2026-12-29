// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk4 implements rg9, sg9 {
    public final /* synthetic */ cl4 a;

    public /* synthetic */ rk4(cl4 cl4Var) {
        this.a = cl4Var;
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        wk4 wk4Var;
        cl4 cl4Var = this.a;
        if (cl4Var.N.c()) {
            zk4 zk4Var = (zk4) view;
            if (!cl4Var.n) {
                if (i != cl4Var.O || (wk4Var = cl4Var.N) == null) {
                    cl4Var.i(zk4Var.b, i);
                    return;
                } else {
                    wk4Var.f();
                    return;
                }
            }
            if (i != 0) {
                int M = nm.M(6.0f);
                RectF rectF = zk4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                cl4Var.N.i(zk4Var.b.a);
            }
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        cl4 cl4Var = this.a;
        if (!cl4Var.N.c() || cl4Var.n || !cl4Var.N.g((zk4) view)) {
            return false;
        }
        cl4Var.J.j1(true);
        return true;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
