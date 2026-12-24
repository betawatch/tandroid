// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class be8 extends si9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ he8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public be8(he8 he8Var, int i) {
        this.b = he8Var;
        this.a = i;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        he8 he8Var = this.b;
        he8Var.h();
        if (he8Var.L != null) {
            if (he8Var.K == null || !he8Var.b()) {
                return;
            }
            he8Var.K.q(false);
            return;
        }
        oe8 oe8Var = he8Var.q0;
        r8b r8bVar = this.a ? oe8Var.c : oe8Var.b;
        if (r8bVar == null || !he8Var.b()) {
            return;
        }
        r8bVar.a();
    }
}
