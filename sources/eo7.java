// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eo7 extends e91 {
    public final /* synthetic */ ep7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo7(ep7 ep7Var) {
        super(3600000);
        this.e = ep7Var;
    }

    @Override // e91
    public final void e(int i, Object obj, rvc rvcVar) {
        sr7.a0(i).a.b(new k43(i, rvcVar, (byte) 29));
    }

    @Override // e91
    public final void f(int i, Object obj, long j, d91 d91Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new k25((Object) d91Var, (byte) 21));
    }

    @Override // e91
    public final void g(int i, Object obj, Object obj2) {
        sr7.a0(i).a.b(new do7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // e91
    public final boolean j(Object obj) {
        return false;
    }
}
