// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d79 extends c79 {
    public final /* synthetic */ f79 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d79(f79 f79Var, c79 c79Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(c79Var, f79Var.l, f79Var.w, reactionCount, z, f79Var.y);
        this.g0 = f79Var;
    }

    @Override // c79
    public final float j() {
        return this.g0.a;
    }

    @Override // c79
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // c79
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override // c79
    public final boolean m() {
        f79 f79Var = this.g0;
        int e1 = f79Var.x.e1();
        long c1 = f79Var.x.c1();
        a79 a79Var = a79.B;
        if (a79Var == null) {
            return false;
        }
        int i = a79Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = a79Var.o;
        return ((j != 0 && c1 == j) || e1 == a79Var.n) && a79Var.p.equals(this.r);
    }

    @Override // c79
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
