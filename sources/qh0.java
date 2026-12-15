// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qh0 implements ph0 {
    public final /* synthetic */ lua a;

    public qh0(lua luaVar) {
        this.a = luaVar;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        lua luaVar = this.a;
        if (c) {
            luaVar.j(null, luaVar.E);
            return;
        }
        lv8 lv8Var = luaVar.u;
        if (lv8Var != null) {
            ((j65) lv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}
