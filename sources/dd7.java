// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dd7 extends c71 {
    public final /* synthetic */ ce7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd7(ce7 ce7Var) {
        super(3600000);
        this.e = ce7Var;
    }

    @Override // c71
    public final void e(int i, Object obj, zec zecVar) {
        rg7.a0(i).a.c(new rl3(i, zecVar, (byte) 27));
    }

    @Override // c71
    public final void f(int i, Object obj, long j, b71 b71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new hc((byte) 0), new vu4((Object) b71Var, (byte) 20));
    }

    @Override // c71
    public final void g(int i, Object obj, Object obj2) {
        rg7.a0(i).a.c(new rl3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override // c71
    public final boolean j(Object obj) {
        return false;
    }
}
