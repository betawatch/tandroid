// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho4 implements do9, eo9 {
    public final /* synthetic */ so4 a;

    public /* synthetic */ ho4(so4 so4Var) {
        this.a = so4Var;
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        no4 no4Var;
        so4 so4Var = this.a;
        if (so4Var.N.b()) {
            qo4 qo4Var = (qo4) view;
            if (!so4Var.n) {
                if (i != so4Var.O || (no4Var = so4Var.N) == null) {
                    so4Var.i(qo4Var.b, i);
                    return;
                } else {
                    no4Var.f();
                    return;
                }
            }
            if (i != 0) {
                int M = an.M(6.0f);
                RectF rectF = qo4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                so4Var.N.n(qo4Var.b.a);
            }
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        so4 so4Var = this.a;
        if (!so4Var.N.b() || so4Var.n || !so4Var.N.i((qo4) view)) {
            return false;
        }
        so4Var.J.j1(true);
        return true;
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
