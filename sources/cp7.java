// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getWebBrowserSettings;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cp7 extends da1 {
    public final /* synthetic */ cq7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp7(cq7 cq7Var) {
        super(3600000);
        this.e = cq7Var;
    }

    @Override // da1
    public final void e(int i, Object obj, vwc vwcVar) {
        qs7.a0(i).a.b(new l53(i, vwcVar, (byte) 28));
    }

    @Override // da1
    public final void f(int i, Object obj, long j, ca1 ca1Var) {
        TLMethod_account_getWebBrowserSettings tLMethod_account_getWebBrowserSettings = new TLMethod_account_getWebBrowserSettings();
        tLMethod_account_getWebBrowserSettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod_account_getWebBrowserSettings, new oc((byte) 0), new m35((Object) ca1Var, (byte) 21));
    }

    @Override // da1
    public final void g(int i, Object obj, Object obj2) {
        qs7.a0(i).a.b(new l53(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // da1
    public final boolean j(Object obj) {
        return false;
    }
}
