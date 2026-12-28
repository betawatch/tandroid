// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hi7 extends u81 {
    public final /* synthetic */ gj7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi7(gj7 gj7Var) {
        super(3600000);
        this.e = gj7Var;
    }

    @Override // u81
    public final void e(int i, Object obj, w7f w7fVar) {
        xl7.b0(i).a.b(new k23(i, w7fVar, (byte) 28));
    }

    @Override // u81
    public final void f(int i, Object obj, long j, t81 t81Var) {
        ild ildVar = new ild();
        ildVar.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(ildVar, new lc((byte) 0), new iz4(t81Var, (byte) 21));
    }

    @Override // u81
    public final void g(int i, Object obj, Object obj2) {
        xl7.b0(i).a.b(new k23(i, (v4d) obj2, (byte) 29));
    }

    @Override // u81
    public final boolean j(Object obj) {
        return false;
    }
}
