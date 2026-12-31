// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l0a extends n99 {
    public final /* synthetic */ m0a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0a(m0a m0aVar, int i, View view, sqc sqcVar, wue wueVar) {
        super(null, i, view, sqcVar, true, wueVar);
        this.g0 = m0aVar;
    }

    @Override // n99
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // n99
    public final boolean h() {
        return !e();
    }

    @Override // n99
    public final int i() {
        return 18;
    }

    @Override // n99
    public final void s(float f) {
        int i = this.h;
        m0a m0aVar = this.g0;
        boolean z = m0aVar.e;
        n0a n0aVar = m0aVar.s;
        this.M = en2.f(f, i, ave.u0(z ? ave.ok : ave.gb, n0aVar.c));
        int f2 = en2.f(f, this.f, m0aVar.e ? ave.u0(ave.lk, n0aVar.c) : 0);
        this.N = f2;
        this.M = ave.s(f2, this.M);
        this.O = en2.f(f, this.g, m0aVar.e ? 1526726655 : ave.u0(ave.hb, n0aVar.c));
    }
}
