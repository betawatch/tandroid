// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a78 extends kb9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ g78 b;

    /* JADX WARN: Multi-variable type inference failed */
    public a78(g78 g78Var, int i) {
        this.b = g78Var;
        this.a = i;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        g78 g78Var = this.b;
        g78Var.h();
        if (g78Var.L != null) {
            if (g78Var.K == null || !g78Var.b()) {
                return;
            }
            g78Var.K.o(false);
            return;
        }
        n78 n78Var = g78Var.q0;
        v0b v0bVar = this.a ? n78Var.c : n78Var.b;
        if (v0bVar == null || !g78Var.b()) {
            return;
        }
        v0bVar.a();
    }
}
