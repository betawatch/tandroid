// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gf7 extends n71 {
    public final /* synthetic */ fg7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf7(fg7 fg7Var) {
        super(3600000);
        this.e = fg7Var;
    }

    @Override // n71
    public final void e(int i, Object obj, lhc lhcVar) {
        vi7.a0(i).a.c(new lm3(i, lhcVar, (byte) 27));
    }

    @Override // n71
    public final void f(int i, Object obj, long j, m71 m71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new hc((byte) 0), new fw4((Object) m71Var, (byte) 21));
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
