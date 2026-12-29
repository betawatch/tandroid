// default package

import android.graphics.Color;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qn0 extends nn0 {
    public final /* synthetic */ ule s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn0(ule uleVar, ule uleVar2) {
        super(uleVar);
        this.s = uleVar2;
    }

    @Override // nn0, an0
    public final int D0() {
        ule uleVar = this.s;
        if (yle.h1(uleVar)) {
            return yle.u0(yle.qa, uleVar);
        }
        return 0;
    }

    @Override // nn0, an0
    public final int N1() {
        ule uleVar = this.s;
        return yle.h1(uleVar) ? yle.u0(yle.ra, uleVar) : a(this.b);
    }

    @Override // nn0, an0
    public final int O0() {
        int a = a(this.d);
        ule uleVar = this.s;
        if (!yle.h1(uleVar) || Color.alpha(yle.u0(yle.qa, uleVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // nn0
    public final float b() {
        return yle.h1(this.s) ? nm.O(1.0f) : this.r;
    }

    @Override // nn0
    public final float c() {
        return yle.h1(this.s) ? nm.O(2.25f) : this.n;
    }

    @Override // nn0, an0
    public final int k0() {
        int a = a(this.c);
        ule uleVar = this.s;
        if (!yle.h1(uleVar) || Color.alpha(yle.u0(yle.qa, uleVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // nn0, an0
    public final float u1() {
        return nm.O(0.6f);
    }

    @Override // nn0, an0
    public final int v1() {
        ule uleVar = this.s;
        if (yle.h1(uleVar)) {
            return yle.u0(yle.sa, uleVar);
        }
        return 0;
    }
}
