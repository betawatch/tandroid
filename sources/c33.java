// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c33 implements jz4, s78 {
    public final /* synthetic */ h33 a;

    public /* synthetic */ c33(h33 h33Var) {
        this.a = h33Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        WindowInsets g = w9fVar.g();
        h33 h33Var = this.a;
        h33Var.n0(g);
        h33Var.S1.a(w9fVar.a.f(8).d > 0, true);
        return w9f.b;
    }

    @Override // jz4
    public final void a(int i) {
        int min = Math.min(i, an.M(144.0f));
        if (i > 0) {
            min -= an.M(8.0f);
        }
        h33 h33Var = this.a;
        if (h33Var.f2 != min) {
            h33Var.f2 = min;
            h33Var.R1.a(min);
            h33Var.b2.postOnAnimation(new xc2(h33Var, (byte) 22));
        }
    }
}
