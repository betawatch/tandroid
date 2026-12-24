// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dl9 extends lp9 {
    public final /* synthetic */ di6 a;
    public final /* synthetic */ jl9 b;

    public dl9(jl9 jl9Var, di6 di6Var) {
        this.b = jl9Var;
        this.a = di6Var;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        jl9 jl9Var = this.b;
        if (jl9Var.x && jl9Var.y && !jl9Var.w) {
            int M0 = this.a.M0();
            int b = jl9Var.f.b() - 1;
            loadCount = jl9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                jl9Var.c();
            }
        }
    }
}
