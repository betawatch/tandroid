// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r89 extends ed9 {
    public final /* synthetic */ u86 a;
    public final /* synthetic */ x89 b;

    public r89(x89 x89Var, u86 u86Var) {
        this.b = x89Var;
        this.a = u86Var;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        x89 x89Var = this.b;
        if (x89Var.x && x89Var.y && !x89Var.w) {
            int M0 = this.a.M0();
            int b = x89Var.f.b() - 1;
            loadCount = x89Var.getLoadCount();
            if (M0 >= b - loadCount) {
                x89Var.c();
            }
        }
    }
}
