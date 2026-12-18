// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn4 implements qm9, rm9 {
    public final /* synthetic */ wn4 a;

    public /* synthetic */ mn4(wn4 wn4Var) {
        this.a = wn4Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        wn4 wn4Var = this.a;
        if (!wn4Var.N.b() || wn4Var.n || !wn4Var.N.f((un4) view)) {
            return false;
        }
        wn4Var.J.i1(true);
        return true;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        rn4 rn4Var;
        wn4 wn4Var = this.a;
        if (wn4Var.N.b()) {
            un4 un4Var = (un4) view;
            if (!wn4Var.n) {
                if (i != wn4Var.O || (rn4Var = wn4Var.N) == null) {
                    wn4Var.i(un4Var.b, i);
                    return;
                } else {
                    rn4Var.e();
                    return;
                }
            }
            if (i != 0) {
                int M = cm.M(6.0f);
                RectF rectF = un4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                wn4Var.N.j(un4Var.b.a);
            }
        }
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
