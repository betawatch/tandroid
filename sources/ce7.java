// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ce7 extends c71 {
    public final /* synthetic */ ef7 e;

    public ce7(ef7 ef7Var) {
        this.e = ef7Var;
    }

    @Override // c71
    public final void e(int i, Object obj, ggc ggcVar) {
        this.e.getMessagesStorage().a.c(new ae7(i, (f) ggcVar, (byte) 0));
    }

    @Override // c71
    public final void f(int i, Object obj, long j, b71 b71Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new be7(b71Var, (byte) 0));
    }

    @Override // c71
    public final void g(int i, Object obj, Object obj2) {
        uh7.a0(i).a.c(new tl3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override // c71
    public final boolean j(Object obj) {
        return false;
    }
}
