// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rc9 extends qc9 {
    public final /* synthetic */ tc9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc9(tc9 tc9Var, qc9 qc9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(qc9Var, tc9Var.l, tc9Var.w, reactionCount, z, tc9Var.y);
        this.g0 = tc9Var;
    }

    @Override // qc9
    public final float j() {
        return this.g0.a;
    }

    @Override // qc9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // qc9
    public final boolean l() {
        return this.g0.x.P3();
    }

    @Override // qc9
    public final boolean m() {
        tc9 tc9Var = this.g0;
        int f1 = tc9Var.x.f1();
        long d1 = tc9Var.x.d1();
        oc9 oc9Var = oc9.B;
        if (oc9Var == null) {
            return false;
        }
        int i = oc9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = oc9Var.o;
        return ((j != 0 && d1 == j) || f1 == oc9Var.n) && oc9Var.p.equals(this.r);
    }

    @Override // qc9
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
