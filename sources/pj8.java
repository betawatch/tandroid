// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pj8 extends lo9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ vj8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public pj8(vj8 vj8Var, int i) {
        this.b = vj8Var;
        this.a = i;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vj8 vj8Var = this.b;
        vj8Var.h();
        if (vj8Var.O != null) {
            if (vj8Var.N == null || !vj8Var.b()) {
                return;
            }
            vj8Var.N.q(false);
            return;
        }
        ck8 ck8Var = vj8Var.t0;
        qfb qfbVar = this.a ? ck8Var.c : ck8Var.b;
        if (qfbVar == null || !vj8Var.b()) {
            return;
        }
        qfbVar.a();
    }
}
