// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi4 implements bc9, cc9 {
    public final /* synthetic */ aj4 a;

    public /* synthetic */ qi4(aj4 aj4Var) {
        this.a = aj4Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        aj4 aj4Var = this.a;
        if (!aj4Var.K.b() || aj4Var.n || !aj4Var.K.k((yi4) view)) {
            return false;
        }
        aj4Var.G.i1(true);
        return true;
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        vi4 vi4Var;
        aj4 aj4Var = this.a;
        if (aj4Var.K.b()) {
            yi4 yi4Var = (yi4) view;
            if (!aj4Var.n) {
                if (i != aj4Var.L || (vi4Var = aj4Var.K) == null) {
                    aj4Var.i(yi4Var.b, i);
                    return;
                } else {
                    vi4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = pl.M(6.0f);
                RectF rectF = yi4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                aj4Var.K.p(yi4Var.b.a);
            }
        }
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
