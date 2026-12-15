// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ji7 extends n81 {
    public final /* synthetic */ oj7 e;

    public ji7(oj7 oj7Var) {
        this.e = oj7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, vmc vmcVar) {
        this.e.getMessagesStorage().a.b(new hi7(i, (f) vmcVar, (byte) 0));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new ii7(m81Var, (byte) 0));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        cm7.a0(i).a.b(new f33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 27));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
