// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l99 extends k99 {
    public final /* synthetic */ n99 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l99(n99 n99Var, k99 k99Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(k99Var, n99Var.l, n99Var.w, reactionCount, z, n99Var.y);
        this.g0 = n99Var;
    }

    @Override // k99
    public final float j() {
        return this.g0.a;
    }

    @Override // k99
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // k99
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override // k99
    public final boolean m() {
        n99 n99Var = this.g0;
        int e1 = n99Var.x.e1();
        long c1 = n99Var.x.c1();
        i99 i99Var = i99.B;
        if (i99Var == null) {
            return false;
        }
        int i = i99Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = i99Var.o;
        return ((j != 0 && c1 == j) || e1 == i99Var.n) && i99Var.p.equals(this.r);
    }

    @Override // k99
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
