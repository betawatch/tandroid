// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gg0 implements fg0 {
    public final /* synthetic */ qoa a;

    public gg0(qoa qoaVar) {
        this.a = qoaVar;
    }

    @Override // fg0
    public final void a(gt2 gt2Var) {
        boolean c = gt2Var.c();
        qoa qoaVar = this.a;
        if (c) {
            qoaVar.j(null, qoaVar.E);
            return;
        }
        d39 d39Var = qoaVar.u;
        if (d39Var != null) {
            ((c25) d39Var.b).onConnectionFailed(gt2Var);
        }
    }
}
