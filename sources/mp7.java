// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getAppConfig;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mp7 extends fa1 {
    public final /* synthetic */ pq7 e;

    public mp7(pq7 pq7Var) {
        this.e = pq7Var;
    }

    @Override // fa1
    public final void e(int i, Object obj, dyc dycVar) {
        this.e.getMessagesStorage().a.b(new kp7(i, (e) dycVar, (byte) 0));
    }

    @Override // fa1
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        TLMethod_help_getAppConfig tLMethod_help_getAppConfig = new TLMethod_help_getAppConfig();
        tLMethod_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_help_getAppConfig, new lp7(ea1Var, (byte) 0));
    }

    @Override // fa1
    public final void g(int i, Object obj, Object obj2) {
        et7.a0(i).a.b(new n53(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // fa1
    public final boolean j(Object obj) {
        return false;
    }
}
