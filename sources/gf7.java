// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gf7 extends n71 {
    public final /* synthetic */ fg7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf7(fg7 fg7Var) {
        super(3600000);
        this.e = fg7Var;
    }

    @Override // n71
    public final void e(int i, Object obj, ohc ohcVar) {
        vi7.a0(i).a.c(new lm3(i, ohcVar, (byte) 27));
    }

    @Override // n71
    public final void f(int i, Object obj, long j, m71 m71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new hc((byte) 0), new ew4((Object) m71Var, (byte) 21));
    }

    @Override // n71
    public final void g(int i, Object obj, Object obj2) {
        vi7.a0(i).a.c(new lm3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override // n71
    public final boolean j(Object obj) {
        return false;
    }
}
