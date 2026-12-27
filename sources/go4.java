// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go4 implements en9, fn9 {
    public final /* synthetic */ ro4 a;

    public /* synthetic */ go4(ro4 ro4Var) {
        this.a = ro4Var;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        mo4 mo4Var;
        ro4 ro4Var = this.a;
        if (ro4Var.N.b()) {
            po4 po4Var = (po4) view;
            if (!ro4Var.n) {
                if (i != ro4Var.O || (mo4Var = ro4Var.N) == null) {
                    ro4Var.i(po4Var.b, i);
                    return;
                } else {
                    mo4Var.f();
                    return;
                }
            }
            if (i != 0) {
                int M = an.M(6.0f);
                RectF rectF = po4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                ro4Var.N.n(po4Var.b.a);
            }
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        ro4 ro4Var = this.a;
        if (!ro4Var.N.b() || ro4Var.n || !ro4Var.N.i((po4) view)) {
            return false;
        }
        ro4Var.J.j1(true);
        return true;
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
