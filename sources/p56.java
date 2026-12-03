// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
