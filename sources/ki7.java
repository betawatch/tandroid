// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ki7 extends n81 {
    public final /* synthetic */ lj7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki7(lj7 lj7Var) {
        super(3600000);
        this.e = lj7Var;
    }

    @Override // n81
    public final void e(int i, Object obj, qmc qmcVar) {
        zl7.a0(i).a.b(new f33(i, qmcVar, (byte) 29));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new gy4((Object) m81Var, (byte) 21));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        zl7.a0(i).a.b(new ji7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // n81
    public final boolean j(Object obj) {
        return false;
    }
}
