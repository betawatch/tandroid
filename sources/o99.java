// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o99 extends n99 {
    public final /* synthetic */ q99 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o99(q99 q99Var, n99 n99Var, rqc rqcVar, boolean z) {
        super(n99Var, q99Var.l, q99Var.w, rqcVar, z, q99Var.y);
        this.g0 = q99Var;
    }

    @Override // n99
    public final float j() {
        return this.g0.a;
    }

    @Override // n99
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // n99
    public final qca l() {
        return this.g0.K;
    }

    @Override // n99
    public final boolean m() {
        return this.g0.x.c4();
    }

    @Override // n99
    public final boolean n() {
        q99 q99Var = this.g0;
        int j1 = q99Var.x.j1();
        long h1 = q99Var.x.h1();
        l99 l99Var = l99.B;
        if (l99Var == null) {
            return false;
        }
        int i = l99Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = l99Var.o;
        return ((j != 0 && h1 == j) || j1 == l99Var.n) && l99Var.p.equals(this.r);
    }

    @Override // n99
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
