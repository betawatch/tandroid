// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class og4 implements p79, q79 {
    public final /* synthetic */ yg4 a;

    public /* synthetic */ og4(yg4 yg4Var) {
        this.a = yg4Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        yg4 yg4Var = this.a;
        if (!yg4Var.N.c() || yg4Var.n || !yg4Var.N.j((wg4) view)) {
            return false;
        }
        yg4Var.J.j1(true);
        return true;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        tg4 tg4Var;
        yg4 yg4Var = this.a;
        if (yg4Var.N.c()) {
            wg4 wg4Var = (wg4) view;
            if (!yg4Var.n) {
                if (i != yg4Var.O || (tg4Var = yg4Var.N) == null) {
                    yg4Var.i(wg4Var.b, i);
                    return;
                } else {
                    tg4Var.i();
                    return;
                }
            }
            if (i != 0) {
                int M = pm.M(6.0f);
                RectF rectF = wg4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                yg4Var.N.r(wg4Var.b.a);
            }
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
