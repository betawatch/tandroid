// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kp7 extends z91 {
    public final /* synthetic */ kq7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp7(kq7 kq7Var) {
        super(3600000);
        this.e = kq7Var;
    }

    @Override // z91
    public final void e(int i, Object obj, jhe jheVar) {
        at7.b0(i).a.b(new f53(i, jheVar, (byte) 28));
    }

    @Override // z91
    public final void f(int i, Object obj, long j, y91 y91Var) {
        dtc dtcVar = new dtc();
        dtcVar.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(dtcVar, new oc((byte) 0), new j35(y91Var, (byte) 21));
    }

    @Override // z91
    public final void g(int i, Object obj, Object obj2) {
        at7.b0(i).a.b(new f53(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // z91
    public final boolean j(Object obj) {
        return false;
    }
}
