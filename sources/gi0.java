// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gi0 implements fi0 {
    public final /* synthetic */ gua a;

    public gi0(gua guaVar) {
        this.a = guaVar;
    }

    @Override // fi0
    public final void a(wu2 wu2Var) {
        boolean d = wu2Var.d();
        gua guaVar = this.a;
        if (d) {
            guaVar.j(null, guaVar.E);
            return;
        }
        q8b q8bVar = guaVar.u;
        if (q8bVar != null) {
            ((y75) q8bVar.b).onConnectionFailed(wu2Var);
        }
    }
}
