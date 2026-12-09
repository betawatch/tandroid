// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ob8 extends yf9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ub8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ob8(ub8 ub8Var, int i) {
        this.b = ub8Var;
        this.a = i;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ub8 ub8Var = this.b;
        ub8Var.h();
        if (ub8Var.L != null) {
            if (ub8Var.K == null || !ub8Var.b()) {
                return;
            }
            ub8Var.K.r(false);
            return;
        }
        bc8 bc8Var = ub8Var.q0;
        j5b j5bVar = this.a ? bc8Var.c : bc8Var.b;
        if (j5bVar == null || !ub8Var.b()) {
            return;
        }
        j5bVar.a();
    }
}
