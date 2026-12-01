// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u46 implements qe2 {
    public final /* synthetic */ yk3 a;
    public final /* synthetic */ int b;

    public u46(yk3 yk3Var, int i) {
        this.a = yk3Var;
        this.b = i;
    }

    @Override // qe2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        or7.f(this.b).k(or7.s, new Object[0]);
    }

    @Override // qe2
    public final void a(TLRPC.User user) {
    }
}
