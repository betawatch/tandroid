// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getWebBrowserSettings;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pj7 extends k81 {
    public final /* synthetic */ pk7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj7(pk7 pk7Var) {
        super(3600000);
        this.e = pk7Var;
    }

    @Override // k81
    public final void e(int i, Object obj, vpc vpcVar) {
        en7.a0(i).a.b(new d33(i, vpcVar, (byte) 28));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TLMethod_account_getWebBrowserSettings tLMethod_account_getWebBrowserSettings = new TLMethod_account_getWebBrowserSettings();
        tLMethod_account_getWebBrowserSettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod_account_getWebBrowserSettings, new tc((byte) 0), new ny4((Object) j81Var, (byte) 21));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        en7.a0(i).a.b(new d33(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // k81
    public final boolean j(Object obj) {
        return false;
    }
}
