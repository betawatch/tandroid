// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class uq9 extends yvb {
    public final /* synthetic */ er9 F0;
    public final /* synthetic */ gr9 G0;

    public uq9(gr9 gr9Var, er9 er9Var) {
        this.G0 = gr9Var;
        this.F0 = er9Var;
    }

    @Override // kwb
    public final boolean B() {
        gr9 gr9Var = this.G0;
        CharSequence q = gr9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        gr9Var.m5(q);
        return true;
    }

    @Override // kwb
    public final void C() {
        gr9 gr9Var = this.G0;
        CharSequence q = gr9Var.w3.q();
        if (q != null && q.length() > 0) {
            gr9Var.m5(q);
        }
        gr9Var.H2();
    }

    @Override // yvb, kwb
    public final void E() {
        super.E();
        this.F0.n();
    }

    @Override // kwb
    public final void G() {
        this.G0.j4();
    }

    @Override // kwb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // kwb
    public final void J(float f, float f2) {
        gr9 gr9Var = this.G0;
        gr9Var.B3 = true;
        gr9Var.C3 = f;
        gr9Var.D3 = f2;
    }

    @Override // kwb
    public final boolean i() {
        int size;
        gr9 gr9Var = this.G0;
        uq9 uq9Var = gr9Var.w3;
        ArrayList arrayList = gr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && uq9Var.w() && uq9Var.p0 == 0 && uq9Var.q0 == 0 && uq9Var.r0 <= 0 && uq9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            String l = cv9.n(wl0Var.b) ? ev9.l(cv9.h(wl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (uq9Var.t0 == z2) {
                if (uq9Var.u0 >= (z2 ? l.length() : cv9.y(wl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // kwb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // kwb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
