// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gb9 extends pf9 {
    public final /* synthetic */ pa6 a;
    public final /* synthetic */ mb9 b;

    public gb9(mb9 mb9Var, pa6 pa6Var) {
        this.b = mb9Var;
        this.a = pa6Var;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        mb9 mb9Var = this.b;
        if (mb9Var.x && mb9Var.y && !mb9Var.w) {
            int M0 = this.a.M0();
            int b = mb9Var.f.b() - 1;
            loadCount = mb9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                mb9Var.c();
            }
        }
    }
}
