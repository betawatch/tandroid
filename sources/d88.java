// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d88 extends oc9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ j88 b;

    /* JADX WARN: Multi-variable type inference failed */
    public d88(j88 j88Var, int i) {
        this.b = j88Var;
        this.a = i;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        j88 j88Var = this.b;
        j88Var.h();
        if (j88Var.L != null) {
            if (j88Var.K == null || !j88Var.b()) {
                return;
            }
            j88Var.K.o(false);
            return;
        }
        q88 q88Var = j88Var.q0;
        z1b z1bVar = this.a ? q88Var.c : q88Var.b;
        if (z1bVar == null || !j88Var.b()) {
            return;
        }
        z1bVar.a();
    }
}
