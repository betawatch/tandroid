// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pb9 extends yf9 {
    public final /* synthetic */ ra6 a;
    public final /* synthetic */ vb9 b;

    public pb9(vb9 vb9Var, ra6 ra6Var) {
        this.b = vb9Var;
        this.a = ra6Var;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        vb9 vb9Var = this.b;
        if (vb9Var.x && vb9Var.y && !vb9Var.w) {
            int M0 = this.a.M0();
            int b = vb9Var.f.b() - 1;
            loadCount = vb9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                vb9Var.c();
            }
        }
    }
}
