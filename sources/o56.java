// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o56 implements df2 {
    public final /* synthetic */ rl3 a;
    public final /* synthetic */ int b;

    public o56(rl3 rl3Var, int i) {
        this.a = rl3Var;
        this.b = i;
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ds7.f(this.b).k(ds7.s, new Object[0]);
    }

    @Override // df2
    public final void a(TLRPC.User user) {
    }
}
