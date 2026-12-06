// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj4 implements rd9, sd9 {
    public final /* synthetic */ nj4 a;

    public /* synthetic */ dj4(nj4 nj4Var) {
        this.a = nj4Var;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        ij4 ij4Var;
        nj4 nj4Var = this.a;
        if (nj4Var.K.b()) {
            lj4 lj4Var = (lj4) view;
            if (!nj4Var.n) {
                if (i != nj4Var.L || (ij4Var = nj4Var.K) == null) {
                    nj4Var.i(lj4Var.b, i);
                    return;
                } else {
                    ij4Var.d();
                    return;
                }
            }
            if (i != 0) {
                int M = ul.M(6.0f);
                RectF rectF = lj4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                nj4Var.K.q(lj4Var.b.a);
            }
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        nj4 nj4Var = this.a;
        if (!nj4Var.K.b() || nj4Var.n || !nj4Var.K.f((lj4) view)) {
            return false;
        }
        nj4Var.G.i1(true);
        return true;
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
