// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qh0 implements ph0 {
    public final /* synthetic */ iua a;

    public qh0(iua iuaVar) {
        this.a = iuaVar;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        iua iuaVar = this.a;
        if (c) {
            iuaVar.j(null, iuaVar.E);
            return;
        }
        iv8 iv8Var = iuaVar.u;
        if (iv8Var != null) {
            ((g65) iv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}
