// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n99 extends m99 {
    public final /* synthetic */ p99 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n99(p99 p99Var, m99 m99Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(m99Var, p99Var.l, p99Var.w, reactionCount, z, p99Var.y);
        this.g0 = p99Var;
    }

    @Override // m99
    public final float j() {
        return this.g0.a;
    }

    @Override // m99
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // m99
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override // m99
    public final boolean m() {
        p99 p99Var = this.g0;
        int e1 = p99Var.x.e1();
        long c1 = p99Var.x.c1();
        k99 k99Var = k99.B;
        if (k99Var == null) {
            return false;
        }
        int i = k99Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = k99Var.o;
        return ((j != 0 && c1 == j) || e1 == k99Var.n) && k99Var.p.equals(this.r);
    }

    @Override // m99
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
