// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dj8 extends sn9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ jj8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public dj8(jj8 jj8Var, int i) {
        this.b = jj8Var;
        this.a = i;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jj8 jj8Var = this.b;
        jj8Var.h();
        if (jj8Var.O != null) {
            if (jj8Var.N == null || !jj8Var.b()) {
                return;
            }
            jj8Var.N.q(false);
            return;
        }
        qj8 qj8Var = jj8Var.t0;
        reb rebVar = this.a ? qj8Var.c : qj8Var.b;
        if (rebVar == null || !jj8Var.b()) {
            return;
        }
        rebVar.a();
    }
}
