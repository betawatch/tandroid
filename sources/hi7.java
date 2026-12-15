// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hi7 extends n81 {
    public final /* synthetic */ ij7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi7(ij7 ij7Var) {
        super(3600000);
        this.e = ij7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, jmc jmcVar) {
        wl7.a0(i).a.b(new f33(i, jmcVar, (byte) 29));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new ey4((Object) m81Var, (byte) 21));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        wl7.a0(i).a.b(new gi7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
