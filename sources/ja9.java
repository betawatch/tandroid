// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ja9 extends ue9 {
    public final /* synthetic */ l96 a;
    public final /* synthetic */ pa9 b;

    public ja9(pa9 pa9Var, l96 l96Var) {
        this.b = pa9Var;
        this.a = l96Var;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        pa9 pa9Var = this.b;
        if (pa9Var.x && pa9Var.y && !pa9Var.w) {
            int M0 = this.a.M0();
            int b = pa9Var.f.b() - 1;
            loadCount = pa9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                pa9Var.c();
            }
        }
    }
}
