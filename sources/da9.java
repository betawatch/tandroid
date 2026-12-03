// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class da9 extends ca9 {
    public final /* synthetic */ fa9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da9(fa9 fa9Var, ca9 ca9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ca9Var, fa9Var.l, fa9Var.w, reactionCount, z, fa9Var.y);
        this.g0 = fa9Var;
    }

    @Override // ca9
    public final float j() {
        return this.g0.a;
    }

    @Override // ca9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // ca9
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override // ca9
    public final boolean m() {
        fa9 fa9Var = this.g0;
        int e1 = fa9Var.x.e1();
        long c1 = fa9Var.x.c1();
        aa9 aa9Var = aa9.B;
        if (aa9Var == null) {
            return false;
        }
        int i = aa9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = aa9Var.o;
        return ((j != 0 && c1 == j) || e1 == aa9Var.n) && aa9Var.p.equals(this.r);
    }

    @Override // ca9
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
