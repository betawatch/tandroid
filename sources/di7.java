// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class di7 extends n81 {
    public final /* synthetic */ ij7 e;

    public di7(ij7 ij7Var) {
        this.e = ij7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, jmc jmcVar) {
        this.e.getMessagesStorage().a.b(new bi7(i, (f) jmcVar, (byte) 0));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new ci7(m81Var, (byte) 0));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        wl7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
