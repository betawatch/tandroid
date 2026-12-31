// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi4 implements gb9, hb9 {
    public final /* synthetic */ qi4 a;

    public /* synthetic */ gi4(qi4 qi4Var) {
        this.a = qi4Var;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        li4 li4Var;
        qi4 qi4Var = this.a;
        if (qi4Var.N.c()) {
            oi4 oi4Var = (oi4) view;
            if (!qi4Var.n) {
                if (i != qi4Var.O || (li4Var = qi4Var.N) == null) {
                    qi4Var.i(oi4Var.b, i);
                    return;
                } else {
                    li4Var.f();
                    return;
                }
            }
            if (i != 0) {
                int M = pm.M(6.0f);
                RectF rectF = oi4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                qi4Var.N.G(oi4Var.b.a);
            }
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        qi4 qi4Var = this.a;
        if (!qi4Var.N.c() || qi4Var.n || !qi4Var.N.k((oi4) view)) {
            return false;
        }
        qi4Var.J.j1(true);
        return true;
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
