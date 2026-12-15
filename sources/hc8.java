// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hc8 extends rg9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ nc8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public hc8(nc8 nc8Var, int i) {
        this.b = nc8Var;
        this.a = i;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nc8 nc8Var = this.b;
        nc8Var.h();
        if (nc8Var.L != null) {
            if (nc8Var.K == null || !nc8Var.b()) {
                return;
            }
            nc8Var.K.q(false);
            return;
        }
        uc8 uc8Var = nc8Var.q0;
        r6b r6bVar = this.a ? uc8Var.c : uc8Var.b;
        if (r6bVar == null || !nc8Var.b()) {
            return;
        }
        r6bVar.a();
    }
}
