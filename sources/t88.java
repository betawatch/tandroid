// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t88 extends ed9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ z88 b;

    /* JADX WARN: Multi-variable type inference failed */
    public t88(z88 z88Var, int i) {
        this.b = z88Var;
        this.a = i;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z88 z88Var = this.b;
        z88Var.h();
        if (z88Var.L != null) {
            if (z88Var.K == null || !z88Var.b()) {
                return;
            }
            z88Var.K.o(false);
            return;
        }
        g98 g98Var = z88Var.q0;
        s2b s2bVar = this.a ? g98Var.c : g98Var.b;
        if (s2bVar == null || !z88Var.b()) {
            return;
        }
        s2bVar.a();
    }
}
