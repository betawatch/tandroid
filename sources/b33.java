// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b33 implements iz4, v68 {
    public final /* synthetic */ g33 a;

    public /* synthetic */ b33(g33 g33Var) {
        this.a = g33Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        WindowInsets g = h8fVar.g();
        g33 g33Var = this.a;
        g33Var.n0(g);
        g33Var.S1.a(h8fVar.a.f(8).d > 0, true);
        return h8f.b;
    }

    @Override // iz4
    public final void c(int i) {
        int min = Math.min(i, an.M(144.0f));
        if (i > 0) {
            min -= an.M(8.0f);
        }
        g33 g33Var = this.a;
        if (g33Var.f2 != min) {
            g33Var.f2 = min;
            g33Var.R1.a(min);
            g33Var.b2.postOnAnimation(new wc2(g33Var, (byte) 22));
        }
    }
}
