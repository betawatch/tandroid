// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ao7 extends e91 {
    public final /* synthetic */ ep7 e;

    public ao7(ep7 ep7Var) {
        this.e = ep7Var;
    }

    @Override // e91
    public final void e(int i, Object obj, rvc rvcVar) {
        this.e.getMessagesStorage().a.b(new yn7(i, (e) rvcVar, (byte) 0));
    }

    @Override // e91
    public final void f(int i, Object obj, long j, d91 d91Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new zn7(d91Var, (byte) 0));
    }

    @Override // e91
    public final void g(int i, Object obj, Object obj2) {
        sr7.a0(i).a.b(new k43(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override // e91
    public final boolean j(Object obj) {
        return false;
    }
}
