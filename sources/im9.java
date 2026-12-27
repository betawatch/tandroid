// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class im9 extends hm9 {
    public final /* synthetic */ km9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im9(km9 km9Var, hm9 hm9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(hm9Var, km9Var.l, km9Var.w, reactionCount, z, km9Var.y);
        this.g0 = km9Var;
    }

    @Override // hm9
    public final float j() {
        return this.g0.a;
    }

    @Override // hm9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // hm9
    public final gra l() {
        return this.g0.K;
    }

    @Override // hm9
    public final boolean m() {
        return this.g0.x.a4();
    }

    @Override // hm9
    public final boolean n() {
        km9 km9Var = this.g0;
        int i1 = km9Var.x.i1();
        long g1 = km9Var.x.g1();
        fm9 fm9Var = fm9.B;
        if (fm9Var == null) {
            return false;
        }
        int i = fm9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = fm9Var.o;
        return ((j != 0 && g1 == j) || i1 == fm9Var.n) && fm9Var.p.equals(this.r);
    }

    @Override // hm9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
