// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ni7 extends n81 {
    public final /* synthetic */ oj7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni7(oj7 oj7Var) {
        super(3600000);
        this.e = oj7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, vmc vmcVar) {
        cm7.a0(i).a.b(new f33(i, vmcVar, (byte) 29));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new jy4((Object) m81Var, (byte) 21));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        cm7.a0(i).a.b(new mi7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
