// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
