// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ln9 extends zrb {
    public final /* synthetic */ vn9 F0;
    public final /* synthetic */ xn9 G0;

    public ln9(xn9 xn9Var, vn9 vn9Var) {
        this.G0 = xn9Var;
        this.F0 = vn9Var;
    }

    @Override // lsb
    public final boolean B() {
        xn9 xn9Var = this.G0;
        CharSequence q = xn9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        xn9Var.m5(q);
        return true;
    }

    @Override // lsb
    public final void C() {
        xn9 xn9Var = this.G0;
        CharSequence q = xn9Var.v3.q();
        if (q != null && q.length() > 0) {
            xn9Var.m5(q);
        }
        xn9Var.H2();
    }

    @Override // zrb, lsb
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override // lsb
    public final void G() {
        this.G0.j4();
    }

    @Override // lsb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // lsb
    public final void J(float f, float f2) {
        xn9 xn9Var = this.G0;
        xn9Var.A3 = true;
        xn9Var.B3 = f;
        xn9Var.C3 = f2;
    }

    @Override // lsb
    public final boolean i() {
        int size;
        xn9 xn9Var = this.G0;
        ln9 ln9Var = xn9Var.v3;
        ArrayList arrayList = xn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && ln9Var.w() && ln9Var.p0 == 0 && ln9Var.q0 == 0 && ln9Var.r0 <= 0 && ln9Var.s0 == (size = arrayList.size() - 1)) {
            kl0 kl0Var = (kl0) arrayList.get(size);
            String l = ur9.n(kl0Var.b) ? wr9.l(ur9.h(kl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (ln9Var.t0 == z2) {
                if (ln9Var.u0 >= (z2 ? l.length() : ur9.y(kl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // lsb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // lsb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
