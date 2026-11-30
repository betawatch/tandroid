// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q59 extends da9 {
    public final /* synthetic */ a66 a;
    public final /* synthetic */ w59 b;

    public q59(w59 w59Var, a66 a66Var) {
        this.b = w59Var;
        this.a = a66Var;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        w59 w59Var = this.b;
        if (w59Var.x && w59Var.y && !w59Var.w) {
            int M0 = this.a.M0();
            int b = w59Var.f.b() - 1;
            loadCount = w59Var.getLoadCount();
            if (M0 >= b - loadCount) {
                w59Var.c();
            }
        }
    }
}
