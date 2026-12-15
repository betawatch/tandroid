// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k86 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ int b;

    public k86(om3 om3Var, int i) {
        this.a = om3Var;
        this.b = i;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        uv7.f(this.b).k(uv7.s, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
