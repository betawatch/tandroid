// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getWebBrowserSettings;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pp7 extends fa1 {
    public final /* synthetic */ pq7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp7(pq7 pq7Var) {
        super(3600000);
        this.e = pq7Var;
    }

    @Override // fa1
    public final void e(int i, Object obj, dyc dycVar) {
        et7.a0(i).a.b(new n53(i, dycVar, (byte) 28));
    }

    @Override // fa1
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        TLMethod_account_getWebBrowserSettings tLMethod_account_getWebBrowserSettings = new TLMethod_account_getWebBrowserSettings();
        tLMethod_account_getWebBrowserSettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod_account_getWebBrowserSettings, new oc((byte) 0), new o35((Object) ea1Var, (byte) 21));
    }

    @Override // fa1
    public final void g(int i, Object obj, Object obj2) {
        et7.a0(i).a.b(new n53(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // fa1
    public final boolean j(Object obj) {
        return false;
    }
}
