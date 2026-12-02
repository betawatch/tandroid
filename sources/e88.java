// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class e88 extends pc9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ k88 b;

    /* JADX WARN: Multi-variable type inference failed */
    public e88(k88 k88Var, int i) {
        this.b = k88Var;
        this.a = i;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k88 k88Var = this.b;
        k88Var.h();
        if (k88Var.L != null) {
            if (k88Var.K == null || !k88Var.b()) {
                return;
            }
            k88Var.K.o(false);
            return;
        }
        r88 r88Var = k88Var.q0;
        a2b a2bVar = this.a ? r88Var.c : r88Var.b;
        if (a2bVar == null || !k88Var.b()) {
            return;
        }
        a2bVar.a();
    }
}
