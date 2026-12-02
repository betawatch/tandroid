// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
