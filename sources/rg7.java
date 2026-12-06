// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rg7 extends f81 {
    public final /* synthetic */ qh7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg7(qh7 qh7Var) {
        super(3600000);
        this.e = qh7Var;
    }

    @Override // f81
    public final void e(int i, Object obj, fkc fkcVar) {
        gk7.a0(i).a.b(new kn3(i, fkcVar, (byte) 28));
    }

    @Override // f81
    public final void f(int i, Object obj, long j, e81 e81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new sc((byte) 0), new ox4((Object) e81Var, (byte) 21));
    }

    @Override // f81
    public final void g(int i, Object obj, Object obj2) {
        gk7.a0(i).a.b(new kn3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // f81
    public final boolean j(Object obj) {
        return false;
    }
}
