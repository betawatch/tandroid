// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj4 implements ne9, oe9 {
    public final /* synthetic */ rj4 a;

    public /* synthetic */ hj4(rj4 rj4Var) {
        this.a = rj4Var;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        mj4 mj4Var;
        rj4 rj4Var = this.a;
        if (rj4Var.K.b()) {
            pj4 pj4Var = (pj4) view;
            if (!rj4Var.n) {
                if (i != rj4Var.L || (mj4Var = rj4Var.K) == null) {
                    rj4Var.i(pj4Var.b, i);
                    return;
                } else {
                    mj4Var.d();
                    return;
                }
            }
            if (i != 0) {
                int M = am.M(6.0f);
                RectF rectF = pj4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                rj4Var.K.i(pj4Var.b.a);
            }
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        rj4 rj4Var = this.a;
        if (!rj4Var.K.b() || rj4Var.n || !rj4Var.K.f((pj4) view)) {
            return false;
        }
        rj4Var.G.i1(true);
        return true;
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
