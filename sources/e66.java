// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e66 implements if2 {
    public final /* synthetic */ xl3 a;
    public final /* synthetic */ int b;

    public e66(xl3 xl3Var, int i) {
        this.a = xl3Var;
        this.b = i;
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        yt7.f(this.b).k(yt7.s, new Object[0]);
    }

    @Override // if2
    public final void a(TLRPC.User user) {
    }
}
