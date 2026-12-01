// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v46 implements qe2 {
    public final /* synthetic */ yk3 a;
    public final /* synthetic */ int b;

    public v46(yk3 yk3Var, int i) {
        this.a = yk3Var;
        this.b = i;
    }

    @Override // qe2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        nr7.f(this.b).k(nr7.s, new Object[0]);
    }

    @Override // qe2
    public final void a(TLRPC.User user) {
    }
}
