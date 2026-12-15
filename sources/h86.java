// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h86 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ int b;

    public h86(om3 om3Var, int i) {
        this.a = om3Var;
        this.b = i;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        rv7.f(this.b).k(rv7.s, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
