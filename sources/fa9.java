// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fa9 extends ea9 {
    public final /* synthetic */ ha9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa9(ha9 ha9Var, ea9 ea9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ea9Var, ha9Var.l, ha9Var.w, reactionCount, z, ha9Var.y);
        this.g0 = ha9Var;
    }

    @Override // ea9
    public final float j() {
        return this.g0.a;
    }

    @Override // ea9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // ea9
    public final boolean l() {
        return this.g0.x.P3();
    }

    @Override // ea9
    public final boolean m() {
        ha9 ha9Var = this.g0;
        int f1 = ha9Var.x.f1();
        long d1 = ha9Var.x.d1();
        ca9 ca9Var = ca9.B;
        if (ca9Var == null) {
            return false;
        }
        int i = ca9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = ca9Var.o;
        return ((j != 0 && d1 == j) || f1 == ca9Var.n) && ca9Var.p.equals(this.r);
    }

    @Override // ea9
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
