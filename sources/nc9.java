// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nc9 extends xg9 {
    public final /* synthetic */ qb6 a;
    public final /* synthetic */ tc9 b;

    public nc9(tc9 tc9Var, qb6 qb6Var) {
        this.b = tc9Var;
        this.a = qb6Var;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        tc9 tc9Var = this.b;
        if (tc9Var.x && tc9Var.y && !tc9Var.w) {
            int M0 = this.a.M0();
            int b = tc9Var.f.b() - 1;
            loadCount = tc9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                tc9Var.c();
            }
        }
    }
}
