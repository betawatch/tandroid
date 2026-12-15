// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kc8 extends ug9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qc8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public kc8(qc8 qc8Var, int i) {
        this.b = qc8Var;
        this.a = i;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qc8 qc8Var = this.b;
        qc8Var.h();
        if (qc8Var.L != null) {
            if (qc8Var.K == null || !qc8Var.b()) {
                return;
            }
            qc8Var.K.q(false);
            return;
        }
        xc8 xc8Var = qc8Var.q0;
        u6b u6bVar = this.a ? xc8Var.c : xc8Var.b;
        if (u6bVar == null || !qc8Var.b()) {
            return;
        }
        u6bVar.a();
    }
}
