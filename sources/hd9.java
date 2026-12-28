// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hd9 extends gd9 {
    public final /* synthetic */ jd9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd9(jd9 jd9Var, gd9 gd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(gd9Var, jd9Var.l, jd9Var.w, reactionCount, z, jd9Var.y);
        this.g0 = jd9Var;
    }

    @Override // gd9
    public final float j() {
        return this.g0.a;
    }

    @Override // gd9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // gd9
    public final dha l() {
        return this.g0.K;
    }

    @Override // gd9
    public final boolean m() {
        return this.g0.x.b4();
    }

    @Override // gd9
    public final boolean n() {
        jd9 jd9Var = this.g0;
        int j1 = jd9Var.x.j1();
        long h1 = jd9Var.x.h1();
        ed9 ed9Var = ed9.B;
        if (ed9Var == null) {
            return false;
        }
        int i = ed9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = ed9Var.o;
        return ((j != 0 && h1 == j) || j1 == ed9Var.n) && ed9Var.p.equals(this.r);
    }

    @Override // gd9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
