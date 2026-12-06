// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u7d extends d6 {
    public final /* synthetic */ w7d a;

    public u7d(w7d w7dVar) {
        this.a = w7dVar;
    }

    @Override // d6
    public final void b(int i) {
        w7d w7dVar = this.a;
        k97 k97Var = w7dVar.n;
        if (i == -1) {
            w7dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                w7d.a0(w7dVar.d, k97Var, w7dVar.getParentActivity(), w7dVar.r, w7dVar.e);
            }
        } else if (k97Var != null) {
            k97Var.k.with_my_score = false;
            w7dVar.showDialog(qla.B0(w7dVar.getParentActivity(), k97Var, null, false, w7dVar.h));
        }
    }
}
