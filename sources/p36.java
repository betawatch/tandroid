// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p36 implements te2 {
    public final /* synthetic */ bl3 a;
    public final /* synthetic */ int b;

    public p36(bl3 bl3Var, int i) {
        this.a = bl3Var;
        this.b = i;
    }

    @Override // te2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        op7.f(this.b).k(op7.s, new Object[0]);
    }

    @Override // te2
    public final void a(TLRPC.User user) {
    }
}
