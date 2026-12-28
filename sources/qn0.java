// default package

import android.graphics.Color;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qn0 extends nn0 {
    public final /* synthetic */ wie s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn0(wie wieVar, wie wieVar2) {
        super(wieVar);
        this.s = wieVar2;
    }

    @Override // nn0, an0
    public final int D0() {
        wie wieVar = this.s;
        if (aje.h1(wieVar)) {
            return aje.u0(aje.qa, wieVar);
        }
        return 0;
    }

    @Override // nn0, an0
    public final int M1() {
        wie wieVar = this.s;
        return aje.h1(wieVar) ? aje.u0(aje.ra, wieVar) : a(this.b);
    }

    @Override // nn0, an0
    public final int O0() {
        int a = a(this.d);
        wie wieVar = this.s;
        if (!aje.h1(wieVar) || Color.alpha(aje.u0(aje.qa, wieVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // nn0
    public final float b() {
        return aje.h1(this.s) ? nm.O(1.0f) : this.r;
    }

    @Override // nn0
    public final float c() {
        return aje.h1(this.s) ? nm.O(2.25f) : this.n;
    }

    @Override // nn0, an0
    public final int l0() {
        int a = a(this.c);
        wie wieVar = this.s;
        if (!aje.h1(wieVar) || Color.alpha(aje.u0(aje.qa, wieVar)) == 0) {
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
        wie wieVar = this.s;
        if (aje.h1(wieVar)) {
            return aje.u0(aje.sa, wieVar);
        }
        return 0;
    }
}
