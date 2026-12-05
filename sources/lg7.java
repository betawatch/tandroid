// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lg7 extends a81 {
    public final /* synthetic */ kh7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg7(kh7 kh7Var) {
        super(3600000);
        this.e = kh7Var;
    }

    @Override // a81
    public final void e(int i, Object obj, yjc yjcVar) {
        ak7.a0(i).a.b(new en3(i, yjcVar, (byte) 28));
    }

    @Override // a81
    public final void f(int i, Object obj, long j, z71 z71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new qc((byte) 0), new ix4((Object) z71Var, (byte) 21));
    }

    @Override // a81
    public final void g(int i, Object obj, Object obj2) {
        ak7.a0(i).a.b(new en3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // a81
    public final boolean j(Object obj) {
        return false;
    }
}
