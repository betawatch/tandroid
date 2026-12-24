// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uf9 extends tf9 {
    public final /* synthetic */ wf9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf9(wf9 wf9Var, tf9 tf9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(tf9Var, wf9Var.l, wf9Var.w, reactionCount, z, wf9Var.y);
        this.g0 = wf9Var;
    }

    @Override // tf9
    public final float j() {
        return this.g0.a;
    }

    @Override // tf9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // tf9
    public final wja l() {
        return this.g0.K;
    }

    @Override // tf9
    public final boolean m() {
        return this.g0.x.Y3();
    }

    @Override // tf9
    public final boolean n() {
        wf9 wf9Var = this.g0;
        int i1 = wf9Var.x.i1();
        long g1 = wf9Var.x.g1();
        rf9 rf9Var = rf9.B;
        if (rf9Var == null) {
            return false;
        }
        int i = rf9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = rf9Var.o;
        return ((j != 0 && g1 == j) || i1 == rf9Var.n) && rf9Var.p.equals(this.r);
    }

    @Override // tf9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
