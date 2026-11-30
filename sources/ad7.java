// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ad7 extends c71 {
    public final /* synthetic */ ce7 e;

    public ad7(ce7 ce7Var) {
        this.e = ce7Var;
    }

    @Override // c71
    public final void e(int i, Object obj, zec zecVar) {
        this.e.getMessagesStorage().a.c(new yc7(i, (f) zecVar, (byte) 0));
    }

    @Override // c71
    public final void f(int i, Object obj, long j, b71 b71Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new zc7(b71Var, (byte) 0));
    }

    @Override // c71
    public final void g(int i, Object obj, Object obj2) {
        rg7.a0(i).a.c(new rl3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override // c71
    public final boolean j(Object obj) {
        return false;
    }
}
