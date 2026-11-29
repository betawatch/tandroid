// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k79 extends j79 {
    public final /* synthetic */ m79 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k79(m79 m79Var, j79 j79Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(j79Var, m79Var.l, m79Var.w, reactionCount, z, m79Var.y);
        this.g0 = m79Var;
    }

    @Override // j79
    public final float j() {
        return this.g0.a;
    }

    @Override // j79
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // j79
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override // j79
    public final boolean m() {
        m79 m79Var = this.g0;
        int e1 = m79Var.x.e1();
        long c1 = m79Var.x.c1();
        h79 h79Var = h79.B;
        if (h79Var == null) {
            return false;
        }
        int i = h79Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = h79Var.o;
        return ((j != 0 && c1 == j) || e1 == h79Var.n) && h79Var.p.equals(this.r);
    }

    @Override // j79
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
