// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m76 implements mf2 {
    public final /* synthetic */ bm3 a;
    public final /* synthetic */ int b;

    public m76(bm3 bm3Var, int i) {
        this.a = bm3Var;
        this.b = i;
    }

    @Override // mf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        dv7.f(this.b).k(dv7.s, new Object[0]);
    }

    @Override // mf2
    public final void a(TLRPC.User user) {
    }
}
