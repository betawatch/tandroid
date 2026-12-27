// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ea1 implements co9 {
    public final /* synthetic */ oo9 a;
    public final /* synthetic */ fa1 b;

    public ea1(fa1 fa1Var, oo9 oo9Var) {
        this.b = fa1Var;
        this.a = oo9Var;
    }

    @Override // co9
    public final void e(int i, View view) {
        ua1 ua1Var = this.b.f;
        oo9 oo9Var = this.a;
        ga1 ga1Var = (ga1) oo9Var.getAdapter();
        na1 na1Var = (na1) ga1Var.e.get(i);
        if (view instanceof v1b) {
            int i2 = ua1.K;
            ua1Var.c(na1Var, (pa1) ga1Var, oo9Var);
        } else {
            ja1 ja1Var = ua1Var.J;
            if (ja1Var != null) {
                ja1Var.f(na1Var.c, na1Var.d, false);
            }
        }
    }
}
