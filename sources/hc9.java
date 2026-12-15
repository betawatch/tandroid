// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hc9 extends rg9 {
    public final /* synthetic */ lb6 a;
    public final /* synthetic */ nc9 b;

    public hc9(nc9 nc9Var, lb6 lb6Var) {
        this.b = nc9Var;
        this.a = lb6Var;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        nc9 nc9Var = this.b;
        if (nc9Var.x && nc9Var.y && !nc9Var.w) {
            int M0 = this.a.M0();
            int b = nc9Var.f.b() - 1;
            loadCount = nc9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                nc9Var.c();
            }
        }
    }
}
