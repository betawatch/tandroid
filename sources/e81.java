// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e81 implements zb9 {
    public final /* synthetic */ lc9 a;
    public final /* synthetic */ f81 b;

    public e81(f81 f81Var, lc9 lc9Var) {
        this.b = f81Var;
        this.a = lc9Var;
    }

    @Override // zb9
    public final void c(int i, View view) {
        u81 u81Var = this.b.f;
        lc9 lc9Var = this.a;
        g81 g81Var = (g81) lc9Var.getAdapter();
        n81 n81Var = (n81) g81Var.e.get(i);
        if (view instanceof xoa) {
            int i2 = u81.H;
            u81Var.c(n81Var, (p81) g81Var, lc9Var);
        } else {
            j81 j81Var = u81Var.G;
            if (j81Var != null) {
                j81Var.h(n81Var.c, n81Var.d, false);
            }
        }
    }
}
