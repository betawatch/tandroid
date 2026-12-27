// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class to7 extends y91 {
    public final /* synthetic */ wp7 e;

    public to7(wp7 wp7Var) {
        this.e = wp7Var;
    }

    @Override // y91
    public final void e(int i, Object obj, xfe xfeVar) {
        this.e.getMessagesStorage().a.b(new ro7(i, (e) xfeVar, (byte) 0));
    }

    @Override // y91
    public final void f(int i, Object obj, long j, x91 x91Var) {
        j1d j1dVar = new j1d();
        j1dVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(j1dVar, new so7(x91Var, (byte) 0));
    }

    @Override // y91
    public final void g(int i, Object obj, Object obj2) {
        ms7.b0(i).a.b(new e53(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // y91
    public final boolean j(Object obj) {
        return false;
    }
}
