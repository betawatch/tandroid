// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class om9 extends nm9 {
    public final /* synthetic */ qm9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om9(qm9 qm9Var, nm9 nm9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(nm9Var, qm9Var.l, qm9Var.w, reactionCount, z, qm9Var.y);
        this.g0 = qm9Var;
    }

    @Override // nm9
    public final float j() {
        return this.g0.a;
    }

    @Override // nm9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // nm9
    public final ora l() {
        return this.g0.K;
    }

    @Override // nm9
    public final boolean m() {
        return this.g0.x.a4();
    }

    @Override // nm9
    public final boolean n() {
        qm9 qm9Var = this.g0;
        int i1 = qm9Var.x.i1();
        long g1 = qm9Var.x.g1();
        lm9 lm9Var = lm9.B;
        if (lm9Var == null) {
            return false;
        }
        int i = lm9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = lm9Var.o;
        return ((j != 0 && g1 == j) || i1 == lm9Var.n) && lm9Var.p.equals(this.r);
    }

    @Override // nm9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
