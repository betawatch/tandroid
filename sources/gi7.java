// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gi7 extends n81 {
    public final /* synthetic */ lj7 e;

    public gi7(lj7 lj7Var) {
        this.e = lj7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, qmc qmcVar) {
        this.e.getMessagesStorage().a.b(new ei7(i, (f) qmcVar, (byte) 0));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new fi7(m81Var, (byte) 0));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        zl7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
