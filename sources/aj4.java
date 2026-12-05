// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj4 implements id9, jd9 {
    public final /* synthetic */ kj4 a;

    public /* synthetic */ aj4(kj4 kj4Var) {
        this.a = kj4Var;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        kj4 kj4Var = this.a;
        if (!kj4Var.K.b() || kj4Var.n || !kj4Var.K.f((ij4) view)) {
            return false;
        }
        kj4Var.G.h1(true);
        return true;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        fj4 fj4Var;
        kj4 kj4Var = this.a;
        if (kj4Var.K.b()) {
            ij4 ij4Var = (ij4) view;
            if (!kj4Var.n) {
                if (i != kj4Var.L || (fj4Var = kj4Var.K) == null) {
                    kj4Var.i(ij4Var.b, i);
                    return;
                } else {
                    fj4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = pl.M(6.0f);
                RectF rectF = ij4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                kj4Var.K.j(ij4Var.b.a);
            }
        }
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
