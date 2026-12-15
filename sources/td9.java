// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class td9 extends sd9 {
    public final /* synthetic */ vd9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td9(vd9 vd9Var, sd9 sd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(sd9Var, vd9Var.l, vd9Var.w, reactionCount, z, vd9Var.y);
        this.g0 = vd9Var;
    }

    @Override // sd9
    public final float j() {
        return this.g0.a;
    }

    @Override // sd9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // sd9
    public final uha l() {
        return this.g0.K;
    }

    @Override // sd9
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override // sd9
    public final boolean n() {
        vd9 vd9Var = this.g0;
        int f1 = vd9Var.x.f1();
        long d1 = vd9Var.x.d1();
        qd9 qd9Var = qd9.B;
        if (qd9Var == null) {
            return false;
        }
        int i = qd9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = qd9Var.o;
        return ((j != 0 && d1 == j) || f1 == qd9Var.n) && qd9Var.p.equals(this.r);
    }

    @Override // sd9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
