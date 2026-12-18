// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pd6 implements xg2 {
    public final /* synthetic */ bp3 a;
    public final /* synthetic */ int b;

    public pd6(bp3 bp3Var, int i) {
        this.a = bp3Var;
        this.b = i;
    }

    @Override // xg2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        v18.f(this.b).k(v18.s, new Object[0]);
    }

    @Override // xg2
    public final void a(TLRPC.User user) {
    }
}
