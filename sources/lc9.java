// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lc9 extends vg9 {
    public final /* synthetic */ ob6 a;
    public final /* synthetic */ rc9 b;

    public lc9(rc9 rc9Var, ob6 ob6Var) {
        this.b = rc9Var;
        this.a = ob6Var;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        rc9 rc9Var = this.b;
        if (rc9Var.x && rc9Var.y && !rc9Var.w) {
            int M0 = this.a.M0();
            int b = rc9Var.f.b() - 1;
            loadCount = rc9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                rc9Var.c();
            }
        }
    }
}
