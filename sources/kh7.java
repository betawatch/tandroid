// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kh7 extends k81 {
    public final /* synthetic */ li7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh7(li7 li7Var) {
        super(3600000);
        this.e = li7Var;
    }

    @Override // k81
    public final void e(int i, Object obj, qkc qkcVar) {
        zk7.a0(i).a.b(new t23(i, qkcVar, (byte) 29));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new sc((byte) 0), new qx4((Object) j81Var, (byte) 21));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        zk7.a0(i).a.b(new jh7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // k81
    public final boolean j(Object obj) {
        return false;
    }
}
