// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ad9 extends zc9 {
    public final /* synthetic */ cd9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad9(cd9 cd9Var, zc9 zc9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(zc9Var, cd9Var.l, cd9Var.w, reactionCount, z, cd9Var.y);
        this.g0 = cd9Var;
    }

    @Override // zc9
    public final float j() {
        return this.g0.a;
    }

    @Override // zc9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // zc9
    public final boolean l() {
        return this.g0.x.P3();
    }

    @Override // zc9
    public final boolean m() {
        cd9 cd9Var = this.g0;
        int f1 = cd9Var.x.f1();
        long d1 = cd9Var.x.d1();
        xc9 xc9Var = xc9.B;
        if (xc9Var == null) {
            return false;
        }
        int i = xc9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = xc9Var.o;
        return ((j != 0 && d1 == j) || f1 == xc9Var.n) && xc9Var.p.equals(this.r);
    }

    @Override // zc9
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
