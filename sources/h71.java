// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h71 implements fa9 {
    public final /* synthetic */ ra9 a;
    public final /* synthetic */ i71 b;

    public h71(i71 i71Var, ra9 ra9Var) {
        this.b = i71Var;
        this.a = ra9Var;
    }

    @Override // fa9
    public final void d(int i, View view) {
        x71 x71Var = this.b.f;
        ra9 ra9Var = this.a;
        j71 j71Var = (j71) ra9Var.getAdapter();
        q71 q71Var = (q71) j71Var.e.get(i);
        if (view instanceof cna) {
            int i2 = x71.H;
            x71Var.c(q71Var, (s71) j71Var, ra9Var);
        } else {
            m71 m71Var = x71Var.G;
            if (m71Var != null) {
                m71Var.g(q71Var.c, q71Var.d, false);
            }
        }
    }
}
