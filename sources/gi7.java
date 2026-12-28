// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gi7 extends u81 {
    public final /* synthetic */ gj7 e;

    public gi7(gj7 gj7Var) {
        this.e = gj7Var;
    }

    @Override // u81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // u81
    public final void e(int i, Object obj, w7f w7fVar) {
        this.e.getMessagesStorage().a.b(new ci7(i, (e) w7fVar, (byte) 1));
    }

    @Override // u81
    public final void f(int i, Object obj, long j, t81 t81Var) {
        nxd nxdVar = new nxd();
        nxdVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(nxdVar, new di7(t81Var, (byte) 1));
    }

    @Override // u81
    public final void g(int i, Object obj, Object obj2) {
        xl7.b0(i).a.b(new k23(i, obj2, (byte) 27));
    }

    @Override // u81
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
