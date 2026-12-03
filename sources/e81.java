// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class e81 implements ac9 {
    public final /* synthetic */ mc9 a;
    public final /* synthetic */ f81 b;

    public e81(f81 f81Var, mc9 mc9Var) {
        this.b = f81Var;
        this.a = mc9Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        u81 u81Var = this.b.f;
        mc9 mc9Var = this.a;
        g81 g81Var = (g81) mc9Var.getAdapter();
        n81 n81Var = (n81) g81Var.e.get(i);
        if (view instanceof yoa) {
            int i2 = u81.H;
            u81Var.c(n81Var, (p81) g81Var, mc9Var);
        } else {
            j81 j81Var = u81Var.G;
            if (j81Var != null) {
                j81Var.h(n81Var.c, n81Var.d, false);
            }
        }
    }
}
