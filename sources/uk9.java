// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uk9 extends tk9 {
    public final /* synthetic */ wk9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk9(wk9 wk9Var, tk9 tk9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(tk9Var, wk9Var.l, wk9Var.w, reactionCount, z, wk9Var.y);
        this.g0 = wk9Var;
    }

    @Override // tk9
    public final float j() {
        return this.g0.a;
    }

    @Override // tk9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // tk9
    public final xpa l() {
        return this.g0.K;
    }

    @Override // tk9
    public final boolean m() {
        return this.g0.x.T3();
    }

    @Override // tk9
    public final boolean n() {
        wk9 wk9Var = this.g0;
        int f1 = wk9Var.x.f1();
        long d1 = wk9Var.x.d1();
        rk9 rk9Var = rk9.B;
        if (rk9Var == null) {
            return false;
        }
        int i = rk9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = rk9Var.o;
        return ((j != 0 && d1 == j) || f1 == rk9Var.n) && rk9Var.p.equals(this.r);
    }

    @Override // tk9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
