// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj4 implements pf9, qf9 {
    public final /* synthetic */ dk4 a;

    public /* synthetic */ tj4(dk4 dk4Var) {
        this.a = dk4Var;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        dk4 dk4Var = this.a;
        if (!dk4Var.K.b() || dk4Var.n || !dk4Var.K.f((bk4) view)) {
            return false;
        }
        dk4Var.G.i1(true);
        return true;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        yj4 yj4Var;
        dk4 dk4Var = this.a;
        if (dk4Var.K.b()) {
            bk4 bk4Var = (bk4) view;
            if (!dk4Var.n) {
                if (i != dk4Var.L || (yj4Var = dk4Var.K) == null) {
                    dk4Var.i(bk4Var.b, i);
                    return;
                } else {
                    yj4Var.d();
                    return;
                }
            }
            if (i != 0) {
                int M = bm.M(6.0f);
                RectF rectF = bk4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                dk4Var.K.v(bk4Var.b.a);
            }
        }
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
