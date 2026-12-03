// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class eh0 implements dh0 {
    public final /* synthetic */ nqa a;

    public eh0(nqa nqaVar) {
        this.a = nqaVar;
    }

    @Override // dh0
    public final void a(ru2 ru2Var) {
        boolean c = ru2Var.c();
        nqa nqaVar = this.a;
        if (c) {
            nqaVar.j(null, nqaVar.E);
            return;
        }
        u59 u59Var = nqaVar.u;
        if (u59Var != null) {
            ((u35) u59Var.b).onConnectionFailed(ru2Var);
        }
    }
}
