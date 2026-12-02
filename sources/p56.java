// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p56 implements df2 {
    public final /* synthetic */ rl3 a;
    public final /* synthetic */ int b;

    public p56(rl3 rl3Var, int i) {
        this.a = rl3Var;
        this.b = i;
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        es7.f(this.b).k(es7.s, new Object[0]);
    }

    @Override // df2
    public final void a(TLRPC.User user) {
    }
}
