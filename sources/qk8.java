// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qk8 extends lp9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ wk8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public qk8(wk8 wk8Var, int i) {
        this.b = wk8Var;
        this.a = i;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wk8 wk8Var = this.b;
        wk8Var.h();
        if (wk8Var.O != null) {
            if (wk8Var.N == null || !wk8Var.b()) {
                return;
            }
            wk8Var.N.q(false);
            return;
        }
        dl8 dl8Var = wk8Var.t0;
        pgb pgbVar = this.a ? dl8Var.c : dl8Var.b;
        if (pgbVar == null || !wk8Var.b()) {
            return;
        }
        pgbVar.a();
    }
}
