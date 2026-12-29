// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k6a extends ye9 {
    public final /* synthetic */ l6a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6a(l6a l6aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ule uleVar) {
        super(null, i, view, tL_reactionCount, true, uleVar);
        this.g0 = l6aVar;
    }

    @Override // ye9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // ye9
    public final boolean h() {
        return !e();
    }

    @Override // ye9
    public final int i() {
        return 18;
    }

    @Override // ye9
    public final void s(float f) {
        int i = this.h;
        l6a l6aVar = this.g0;
        boolean z = l6aVar.e;
        m6a m6aVar = l6aVar.s;
        this.M = so2.f(f, i, yle.u0(z ? yle.ok : yle.gb, m6aVar.c));
        int f2 = so2.f(f, this.f, l6aVar.e ? yle.u0(yle.lk, m6aVar.c) : 0);
        this.N = f2;
        this.M = yle.s(f2, this.M);
        this.O = so2.f(f, this.g, l6aVar.e ? 1526726655 : yle.u0(yle.hb, m6aVar.c));
    }
}
