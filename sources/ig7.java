// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ig7 extends a81 {
    public final /* synthetic */ kh7 e;

    public ig7(kh7 kh7Var) {
        this.e = kh7Var;
    }

    @Override // a81
    public final void e(int i, Object obj, yjc yjcVar) {
        this.e.getMessagesStorage().a.b(new gg7(i, (f) yjcVar, (byte) 0));
    }

    @Override // a81
    public final void f(int i, Object obj, long j, z71 z71Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new hg7(z71Var, (byte) 0));
    }

    @Override // a81
    public final void g(int i, Object obj, Object obj2) {
        ak7.a0(i).a.b(new en3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // a81
    public final boolean j(Object obj) {
        return false;
    }
}
