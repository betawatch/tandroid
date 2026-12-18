// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jj9 extends sn9 {
    public final /* synthetic */ ug6 a;
    public final /* synthetic */ pj9 b;

    public jj9(pj9 pj9Var, ug6 ug6Var) {
        this.b = pj9Var;
        this.a = ug6Var;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        pj9 pj9Var = this.b;
        if (pj9Var.x && pj9Var.y && !pj9Var.w) {
            int M0 = this.a.M0();
            int b = pj9Var.f.b() - 1;
            loadCount = pj9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                pj9Var.c();
            }
        }
    }
}
