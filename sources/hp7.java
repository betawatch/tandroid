// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hp7 extends z91 {
    public final /* synthetic */ kq7 e;

    public hp7(kq7 kq7Var) {
        this.e = kq7Var;
    }

    @Override // z91
    public final void e(int i, Object obj, jhe jheVar) {
        this.e.getMessagesStorage().a.b(new fp7(i, (e) jheVar, (byte) 0));
    }

    @Override // z91
    public final void f(int i, Object obj, long j, y91 y91Var) {
        r2d r2dVar = new r2d();
        r2dVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(r2dVar, new gp7(y91Var, (byte) 0));
    }

    @Override // z91
    public final void g(int i, Object obj, Object obj2) {
        at7.b0(i).a.b(new f53(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // z91
    public final boolean j(Object obj) {
        return false;
    }
}
