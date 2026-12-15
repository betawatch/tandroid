// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hi7 extends n81 {
    public final /* synthetic */ mj7 e;

    public hi7(mj7 mj7Var) {
        this.e = mj7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, smc smcVar) {
        this.e.getMessagesStorage().a.b(new fi7(i, (f) smcVar, (byte) 0));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new gi7(m81Var, (byte) 0));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        am7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
