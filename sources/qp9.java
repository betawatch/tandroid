// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class qp9 extends lub {
    public final /* synthetic */ aq9 F0;
    public final /* synthetic */ cq9 G0;

    public qp9(cq9 cq9Var, aq9 aq9Var) {
        this.G0 = cq9Var;
        this.F0 = aq9Var;
    }

    @Override // xub
    public final boolean B() {
        cq9 cq9Var = this.G0;
        CharSequence q = cq9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        cq9Var.m5(q);
        return true;
    }

    @Override // xub
    public final void C() {
        cq9 cq9Var = this.G0;
        CharSequence q = cq9Var.w3.q();
        if (q != null && q.length() > 0) {
            cq9Var.m5(q);
        }
        cq9Var.H2();
    }

    @Override // lub, xub
    public final void E() {
        super.E();
        this.F0.f();
    }

    @Override // xub
    public final void G() {
        this.G0.j4();
    }

    @Override // xub
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // xub
    public final void J(float f, float f2) {
        cq9 cq9Var = this.G0;
        cq9Var.B3 = true;
        cq9Var.C3 = f;
        cq9Var.D3 = f2;
    }

    @Override // xub
    public final boolean i() {
        int size;
        cq9 cq9Var = this.G0;
        qp9 qp9Var = cq9Var.w3;
        ArrayList arrayList = cq9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && qp9Var.w() && qp9Var.p0 == 0 && qp9Var.q0 == 0 && qp9Var.r0 <= 0 && qp9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            String l = xt9.n(wl0Var.b) ? zt9.l(xt9.h(wl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (qp9Var.t0 == z2) {
                if (qp9Var.u0 >= (z2 ? l.length() : xt9.y(wl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // xub
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // xub
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
