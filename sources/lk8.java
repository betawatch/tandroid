// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lk8 extends fp9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ rk8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public lk8(rk8 rk8Var, int i) {
        this.b = rk8Var;
        this.a = i;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rk8 rk8Var = this.b;
        rk8Var.h();
        if (rk8Var.O != null) {
            if (rk8Var.N == null || !rk8Var.b()) {
                return;
            }
            rk8Var.N.q(false);
            return;
        }
        yk8 yk8Var = rk8Var.t0;
        jgb jgbVar = this.a ? yk8Var.c : yk8Var.b;
        if (jgbVar == null || !rk8Var.b()) {
            return;
        }
        jgbVar.a();
    }
}
