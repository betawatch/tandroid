// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gg0 implements fg0 {
    public final /* synthetic */ jna a;

    public gg0(jna jnaVar) {
        this.a = jnaVar;
    }

    @Override // fg0
    public final void a(ft2 ft2Var) {
        boolean c = ft2Var.c();
        jna jnaVar = this.a;
        if (c) {
            jnaVar.j(null, jnaVar.E);
            return;
        }
        t29 t29Var = jnaVar.u;
        if (t29Var != null) {
            ((i15) t29Var.b).onConnectionFailed(ft2Var);
        }
    }
}
