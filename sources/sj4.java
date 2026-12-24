// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj4 implements qh9, rh9 {
    public final /* synthetic */ ck4 a;

    public /* synthetic */ sj4(ck4 ck4Var) {
        this.a = ck4Var;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        ck4 ck4Var = this.a;
        if (!ck4Var.K.b() || ck4Var.n || !ck4Var.K.h((ak4) view)) {
            return false;
        }
        ck4Var.G.j1(true);
        return true;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        xj4 xj4Var;
        ck4 ck4Var = this.a;
        if (ck4Var.K.b()) {
            ak4 ak4Var = (ak4) view;
            if (!ck4Var.n) {
                if (i != ck4Var.L || (xj4Var = ck4Var.K) == null) {
                    ck4Var.i(ak4Var.b, i);
                    return;
                } else {
                    xj4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = bm.M(6.0f);
                RectF rectF = ak4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                ck4Var.K.A(ak4Var.b.a);
            }
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
