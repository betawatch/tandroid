// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fh0 implements eh0 {
    public final /* synthetic */ oqa a;

    public fh0(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override // eh0
    public final void a(su2 su2Var) {
        boolean c = su2Var.c();
        oqa oqaVar = this.a;
        if (c) {
            oqaVar.j(null, oqaVar.E);
            return;
        }
        v59 v59Var = oqaVar.u;
        if (v59Var != null) {
            ((w35) v59Var.b).onConnectionFailed(su2Var);
        }
    }
}
