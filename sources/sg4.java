// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg4 implements a99, b99 {
    public final /* synthetic */ ch4 a;

    public /* synthetic */ sg4(ch4 ch4Var) {
        this.a = ch4Var;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        xg4 xg4Var;
        ch4 ch4Var = this.a;
        if (ch4Var.K.b()) {
            ah4 ah4Var = (ah4) view;
            if (!ch4Var.n) {
                if (i != ch4Var.L || (xg4Var = ch4Var.K) == null) {
                    ch4Var.i(ah4Var.b, i);
                    return;
                } else {
                    xg4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = gl.M(6.0f);
                RectF rectF = ah4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                ch4Var.K.l(ah4Var.b.a);
            }
        }
    }

    @Override // b99
    public final boolean e(int i, View view) {
        ch4 ch4Var = this.a;
        if (!ch4Var.K.b() || ch4Var.n || !ch4Var.K.g((ah4) view)) {
            return false;
        }
        ch4Var.G.h1(true);
        return true;
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
