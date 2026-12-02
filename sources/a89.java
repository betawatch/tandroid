// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class a89 extends pc9 {
    public final /* synthetic */ a86 a;
    public final /* synthetic */ g89 b;

    public a89(g89 g89Var, a86 a86Var) {
        this.b = g89Var;
        this.a = a86Var;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        g89 g89Var = this.b;
        if (g89Var.x && g89Var.y && !g89Var.w) {
            int M0 = this.a.M0();
            int b = g89Var.f.b() - 1;
            loadCount = g89Var.getLoadCount();
            if (M0 >= b - loadCount) {
                g89Var.c();
            }
        }
    }
}
