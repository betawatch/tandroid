// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
