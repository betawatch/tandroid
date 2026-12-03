// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ln9 extends yrb {
    public final /* synthetic */ vn9 F0;
    public final /* synthetic */ xn9 G0;

    public ln9(xn9 xn9Var, vn9 vn9Var) {
        this.G0 = xn9Var;
        this.F0 = vn9Var;
    }

    @Override // ksb
    public final boolean B() {
        xn9 xn9Var = this.G0;
        CharSequence q = xn9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        xn9Var.m5(q);
        return true;
    }

    @Override // ksb
    public final void C() {
        xn9 xn9Var = this.G0;
        CharSequence q = xn9Var.v3.q();
        if (q != null && q.length() > 0) {
            xn9Var.m5(q);
        }
        xn9Var.H2();
    }

    @Override // yrb, ksb
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override // ksb
    public final void G() {
        this.G0.j4();
    }

    @Override // ksb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // ksb
    public final void J(float f, float f2) {
        xn9 xn9Var = this.G0;
        xn9Var.A3 = true;
        xn9Var.B3 = f;
        xn9Var.C3 = f2;
    }

    @Override // ksb
    public final boolean i() {
        int size;
        xn9 xn9Var = this.G0;
        ln9 ln9Var = xn9Var.v3;
        ArrayList arrayList = xn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && ln9Var.w() && ln9Var.p0 == 0 && ln9Var.q0 == 0 && ln9Var.r0 <= 0 && ln9Var.s0 == (size = arrayList.size() - 1)) {
            jl0 jl0Var = (jl0) arrayList.get(size);
            String l = tr9.n(jl0Var.b) ? vr9.l(tr9.h(jl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (ln9Var.t0 == z2) {
                if (ln9Var.u0 >= (z2 ? l.length() : tr9.y(jl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // ksb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // ksb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
