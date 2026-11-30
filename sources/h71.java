// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h71 implements z89 {
    public final /* synthetic */ l99 a;
    public final /* synthetic */ i71 b;

    public h71(i71 i71Var, l99 l99Var) {
        this.b = i71Var;
        this.a = l99Var;
    }

    @Override // z89
    public final void e(int i, View view) {
        x71 x71Var = this.b.f;
        l99 l99Var = this.a;
        j71 j71Var = (j71) l99Var.getAdapter();
        q71 q71Var = (q71) j71Var.e.get(i);
        if (view instanceof vla) {
            int i2 = x71.H;
            x71Var.c(q71Var, (s71) j71Var, l99Var);
        } else {
            m71 m71Var = x71Var.G;
            if (m71Var != null) {
                m71Var.g(q71Var.c, q71Var.d, false);
            }
        }
    }
}
