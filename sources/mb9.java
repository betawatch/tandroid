// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mb9 extends lb9 {
    public final /* synthetic */ ob9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb9(ob9 ob9Var, lb9 lb9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(lb9Var, ob9Var.l, ob9Var.w, reactionCount, z, ob9Var.y);
        this.g0 = ob9Var;
    }

    @Override // lb9
    public final float j() {
        return this.g0.a;
    }

    @Override // lb9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // lb9
    public final boolean l() {
        return this.g0.x.P3();
    }

    @Override // lb9
    public final boolean m() {
        ob9 ob9Var = this.g0;
        int f1 = ob9Var.x.f1();
        long d1 = ob9Var.x.d1();
        jb9 jb9Var = jb9.B;
        if (jb9Var == null) {
            return false;
        }
        int i = jb9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = jb9Var.o;
        return ((j != 0 && d1 == j) || f1 == jb9Var.n) && jb9Var.p.equals(this.r);
    }

    @Override // lb9
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
