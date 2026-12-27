// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ne6 implements qh2 {
    public final /* synthetic */ yp3 a;
    public final /* synthetic */ int b;

    public ne6(yp3 yp3Var, int i) {
        this.a = yp3Var;
        this.b = i;
    }

    @Override // qh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        q28.f(this.b).k(q28.s, new Object[0]);
    }

    @Override // qh2
    public final void a(TLRPC.User user) {
    }
}
