// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class mn9 extends zrb {
    public final /* synthetic */ wn9 F0;
    public final /* synthetic */ yn9 G0;

    public mn9(yn9 yn9Var, wn9 wn9Var) {
        this.G0 = yn9Var;
        this.F0 = wn9Var;
    }

    @Override // lsb
    public final boolean B() {
        yn9 yn9Var = this.G0;
        CharSequence q = yn9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        yn9Var.m5(q);
        return true;
    }

    @Override // lsb
    public final void C() {
        yn9 yn9Var = this.G0;
        CharSequence q = yn9Var.v3.q();
        if (q != null && q.length() > 0) {
            yn9Var.m5(q);
        }
        yn9Var.H2();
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
        yn9 yn9Var = this.G0;
        yn9Var.A3 = true;
        yn9Var.B3 = f;
        yn9Var.C3 = f2;
    }

    @Override // lsb
    public final boolean i() {
        int size;
        yn9 yn9Var = this.G0;
        mn9 mn9Var = yn9Var.v3;
        ArrayList arrayList = yn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && mn9Var.w() && mn9Var.p0 == 0 && mn9Var.q0 == 0 && mn9Var.r0 <= 0 && mn9Var.s0 == (size = arrayList.size() - 1)) {
            jl0 jl0Var = (jl0) arrayList.get(size);
            String l = ur9.n(jl0Var.b) ? wr9.l(ur9.h(jl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (mn9Var.t0 == z2) {
                if (mn9Var.u0 >= (z2 ? l.length() : ur9.y(jl0Var.b).length())) {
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
