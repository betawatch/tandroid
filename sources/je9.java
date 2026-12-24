// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class je9 extends si9 {
    public final /* synthetic */ cc6 a;
    public final /* synthetic */ pe9 b;

    public je9(pe9 pe9Var, cc6 cc6Var) {
        this.b = pe9Var;
        this.a = cc6Var;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        pe9 pe9Var = this.b;
        if (pe9Var.x && pe9Var.y && !pe9Var.w) {
            int M0 = this.a.M0();
            int b = pe9Var.f.b() - 1;
            loadCount = pe9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                pe9Var.c();
            }
        }
    }
}
