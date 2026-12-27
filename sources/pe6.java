// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pe6 implements rh2 {
    public final /* synthetic */ zp3 a;
    public final /* synthetic */ int b;

    public pe6(zp3 zp3Var, int i) {
        this.a = zp3Var;
        this.b = i;
    }

    @Override // rh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        e38.f(this.b).k(e38.s, new Object[0]);
    }

    @Override // rh2
    public final void a(TLRPC.User user) {
    }
}
