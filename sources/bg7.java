// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bg7 extends a81 {
    public final /* synthetic */ ah7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg7(ah7 ah7Var) {
        super(3600000);
        this.e = ah7Var;
    }

    @Override // a81
    public final void e(int i, Object obj, jic jicVar) {
        pj7.a0(i).a.b(new fn3(i, jicVar, (byte) 28));
    }

    @Override // a81
    public final void f(int i, Object obj, long j, z71 z71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new qc((byte) 0), new ax4((Object) z71Var, (byte) 21));
    }

    @Override // a81
    public final void g(int i, Object obj, Object obj2) {
        pj7.a0(i).a.b(new fn3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // a81
    public final boolean j(Object obj) {
        return false;
    }
}
