// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getAppConfig;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mj7 extends k81 {
    public final /* synthetic */ pk7 e;

    public mj7(pk7 pk7Var) {
        this.e = pk7Var;
    }

    @Override // k81
    public final void e(int i, Object obj, vpc vpcVar) {
        this.e.getMessagesStorage().a.b(new kj7(i, (f) vpcVar, (byte) 0));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TLMethod_help_getAppConfig tLMethod_help_getAppConfig = new TLMethod_help_getAppConfig();
        tLMethod_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_help_getAppConfig, new lj7(j81Var, (byte) 0));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        en7.a0(i).a.b(new d33(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // k81
    public final boolean j(Object obj) {
        return false;
    }
}
