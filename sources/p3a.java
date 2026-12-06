// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p3a extends ub9 {
    public final /* synthetic */ q3a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3a(q3a q3aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, nvb nvbVar) {
        super(null, i, view, tL_reactionCount, true, nvbVar);
        this.g0 = q3aVar;
    }

    @Override // ub9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // ub9
    public final boolean h() {
        return !e();
    }

    @Override // ub9
    public final int i() {
        return 18;
    }

    @Override // ub9
    public final void r(float f) {
        int i = this.h;
        q3a q3aVar = this.g0;
        boolean z = q3aVar.e;
        r3a r3aVar = q3aVar.s;
        this.M = qo2.f(f, i, svb.w0(z ? svb.uk : svb.mb, r3aVar.c));
        int f2 = qo2.f(f, this.f, q3aVar.e ? svb.w0(svb.rk, r3aVar.c) : 0);
        this.N = f2;
        this.M = svb.v(f2, this.M);
        this.O = qo2.f(f, this.g, q3aVar.e ? 1526726655 : svb.w0(svb.nb, r3aVar.c));
    }
}
