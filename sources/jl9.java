// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jl9 extends il9 {
    public final /* synthetic */ ll9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl9(ll9 ll9Var, il9 il9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(il9Var, ll9Var.l, ll9Var.w, reactionCount, z, ll9Var.y);
        this.g0 = ll9Var;
    }

    @Override // il9
    public final float j() {
        return this.g0.a;
    }

    @Override // il9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // il9
    public final hqa l() {
        return this.g0.K;
    }

    @Override // il9
    public final boolean m() {
        return this.g0.x.a4();
    }

    @Override // il9
    public final boolean n() {
        ll9 ll9Var = this.g0;
        int i1 = ll9Var.x.i1();
        long g1 = ll9Var.x.g1();
        gl9 gl9Var = gl9.B;
        if (gl9Var == null) {
            return false;
        }
        int i = gl9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = gl9Var.o;
        return ((j != 0 && g1 == j) || i1 == gl9Var.n) && gl9Var.p.equals(this.r);
    }

    @Override // il9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
