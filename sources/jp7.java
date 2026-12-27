// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jp7 extends z91 {
    public final /* synthetic */ kq7 e;

    public jp7(kq7 kq7Var) {
        this.e = kq7Var;
    }

    @Override // z91
    public final boolean b(Object obj) {
        return true;
    }

    @Override // z91
    public final void e(int i, Object obj, jhe jheVar) {
        this.e.getMessagesStorage().a.b(new fp7(i, (e) jheVar, (byte) 1));
    }

    @Override // z91
    public final void f(int i, Object obj, long j, y91 y91Var) {
        m5d m5dVar = new m5d();
        m5dVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(m5dVar, new gp7(y91Var, (byte) 1));
    }

    @Override // z91
    public final void g(int i, Object obj, Object obj2) {
        at7.b0(i).a.b(new f53(i, obj2, (byte) 27));
    }

    @Override // z91
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
