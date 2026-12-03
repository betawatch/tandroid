// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q56 implements ef2 {
    public final /* synthetic */ sl3 a;
    public final /* synthetic */ int b;

    public q56(sl3 sl3Var, int i) {
        this.a = sl3Var;
        this.b = i;
    }

    @Override // ef2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        es7.f(this.b).k(es7.s, new Object[0]);
    }

    @Override // ef2
    public final void a(TLRPC.User user) {
    }
}
