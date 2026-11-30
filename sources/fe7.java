// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fe7 extends c71 {
    public final /* synthetic */ ef7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe7(ef7 ef7Var) {
        super(3600000);
        this.e = ef7Var;
    }

    @Override // c71
    public final void e(int i, Object obj, ggc ggcVar) {
        uh7.a0(i).a.c(new tl3(i, ggcVar, (byte) 27));
    }

    @Override // c71
    public final void f(int i, Object obj, long j, b71 b71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new ic((byte) 0), new iv4((Object) b71Var, (byte) 21));
    }

    @Override // c71
    public final void g(int i, Object obj, Object obj2) {
        uh7.a0(i).a.c(new tl3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override // c71
    public final boolean j(Object obj) {
        return false;
    }
}
