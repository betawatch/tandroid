// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class df7 extends n71 {
    public final /* synthetic */ fg7 e;

    public df7(fg7 fg7Var) {
        this.e = fg7Var;
    }

    @Override // n71
    public final void e(int i, Object obj, ohc ohcVar) {
        this.e.getMessagesStorage().a.c(new bf7(i, (f) ohcVar, (byte) 0));
    }

    @Override // n71
    public final void f(int i, Object obj, long j, m71 m71Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new cf7(m71Var, (byte) 0));
    }

    @Override // n71
    public final void g(int i, Object obj, Object obj2) {
        vi7.a0(i).a.c(new lm3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override // n71
    public final boolean j(Object obj) {
        return false;
    }
}
