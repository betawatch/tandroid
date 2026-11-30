// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t58 extends da9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ z58 b;

    /* JADX WARN: Multi-variable type inference failed */
    public t58(z58 z58Var, int i) {
        this.b = z58Var;
        this.a = i;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z58 z58Var = this.b;
        z58Var.h();
        if (z58Var.L != null) {
            if (z58Var.K == null || !z58Var.b()) {
                return;
            }
            z58Var.K.o(false);
            return;
        }
        g68 g68Var = z58Var.q0;
        nza nzaVar = this.a ? g68Var.c : g68Var.b;
        if (nzaVar == null || !z58Var.b()) {
            return;
        }
        nzaVar.a();
    }
}
