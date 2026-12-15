// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kc9 extends ug9 {
    public final /* synthetic */ nb6 a;
    public final /* synthetic */ qc9 b;

    public kc9(qc9 qc9Var, nb6 nb6Var) {
        this.b = qc9Var;
        this.a = nb6Var;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        qc9 qc9Var = this.b;
        if (qc9Var.x && qc9Var.y && !qc9Var.w) {
            int M0 = this.a.M0();
            int b = qc9Var.f.b() - 1;
            loadCount = qc9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                qc9Var.c();
            }
        }
    }
}
