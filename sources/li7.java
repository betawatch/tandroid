// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class li7 extends n81 {
    public final /* synthetic */ mj7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li7(mj7 mj7Var) {
        super(3600000);
        this.e = mj7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, smc smcVar) {
        am7.a0(i).a.b(new f33(i, smcVar, (byte) 29));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new hy4((Object) m81Var, (byte) 21));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        am7.a0(i).a.b(new ki7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
