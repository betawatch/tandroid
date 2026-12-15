// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lc8 extends vg9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ rc8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public lc8(rc8 rc8Var, int i) {
        this.b = rc8Var;
        this.a = i;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rc8 rc8Var = this.b;
        rc8Var.h();
        if (rc8Var.L != null) {
            if (rc8Var.K == null || !rc8Var.b()) {
                return;
            }
            rc8Var.K.q(false);
            return;
        }
        yc8 yc8Var = rc8Var.q0;
        v6b v6bVar = this.a ? yc8Var.c : yc8Var.b;
        if (v6bVar == null || !rc8Var.b()) {
            return;
        }
        v6bVar.a();
    }
}
