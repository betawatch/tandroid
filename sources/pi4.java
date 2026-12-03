// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements ac9, bc9 {
    public final /* synthetic */ zi4 a;

    public /* synthetic */ pi4(zi4 zi4Var) {
        this.a = zi4Var;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        zi4 zi4Var = this.a;
        if (!zi4Var.K.b() || zi4Var.n || !zi4Var.K.k((xi4) view)) {
            return false;
        }
        zi4Var.G.i1(true);
        return true;
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ac9
    public final void h(float f, float f2, int i, View view) {
        ui4 ui4Var;
        zi4 zi4Var = this.a;
        if (zi4Var.K.b()) {
            xi4 xi4Var = (xi4) view;
            if (!zi4Var.n) {
                if (i != zi4Var.L || (ui4Var = zi4Var.K) == null) {
                    zi4Var.i(xi4Var.b, i);
                    return;
                } else {
                    ui4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = ol.M(6.0f);
                RectF rectF = xi4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                zi4Var.K.p(xi4Var.b.a);
            }
        }
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
