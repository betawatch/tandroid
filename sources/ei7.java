// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ei7 extends u81 {
    public final /* synthetic */ gj7 e;

    public ei7(gj7 gj7Var) {
        this.e = gj7Var;
    }

    @Override // u81
    public final void e(int i, Object obj, w7f w7fVar) {
        this.e.getMessagesStorage().a.b(new ci7(i, (e) w7fVar, (byte) 0));
    }

    @Override // u81
    public final void f(int i, Object obj, long j, t81 t81Var) {
        uud uudVar = new uud();
        uudVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(uudVar, new di7(t81Var, (byte) 0));
    }

    @Override // u81
    public final void g(int i, Object obj, Object obj2) {
        xl7.b0(i).a.b(new k23(i, (l8d) obj2, (byte) 26));
    }

    @Override // u81
    public final boolean j(Object obj) {
        return false;
    }
}
