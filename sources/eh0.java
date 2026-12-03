// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class eh0 implements dh0 {
    public final /* synthetic */ oqa a;

    public eh0(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override // dh0
    public final void a(ru2 ru2Var) {
        boolean c = ru2Var.c();
        oqa oqaVar = this.a;
        if (c) {
            oqaVar.j(null, oqaVar.E);
            return;
        }
        v59 v59Var = oqaVar.u;
        if (v59Var != null) {
            ((v35) v59Var.b).onConnectionFailed(ru2Var);
        }
    }
}
