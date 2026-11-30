// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j89 extends i89 {
    public final /* synthetic */ l89 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j89(l89 l89Var, i89 i89Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(i89Var, l89Var.l, l89Var.w, reactionCount, z, l89Var.y);
        this.g0 = l89Var;
    }

    @Override // i89
    public final float j() {
        return this.g0.a;
    }

    @Override // i89
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // i89
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override // i89
    public final boolean m() {
        l89 l89Var = this.g0;
        int e1 = l89Var.x.e1();
        long c1 = l89Var.x.c1();
        g89 g89Var = g89.B;
        if (g89Var == null) {
            return false;
        }
        int i = g89Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = g89Var.o;
        return ((j != 0 && c1 == j) || e1 == g89Var.n) && g89Var.p.equals(this.r);
    }

    @Override // i89
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
