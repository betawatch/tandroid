// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ag7 extends z71 {
    public final /* synthetic */ zg7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag7(zg7 zg7Var) {
        super(3600000);
        this.e = zg7Var;
    }

    @Override // z71
    public final void e(int i, Object obj, jic jicVar) {
        pj7.a0(i).a.c(new en3(i, jicVar, (byte) 28));
    }

    @Override // z71
    public final void f(int i, Object obj, long j, y71 y71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new pc((byte) 0), new zw4((Object) y71Var, (byte) 21));
    }

    @Override // z71
    public final void g(int i, Object obj, Object obj2) {
        pj7.a0(i).a.c(new en3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // z71
    public final boolean j(Object obj) {
        return false;
    }
}
