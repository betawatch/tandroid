// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class iy9 extends hod {
    public final /* synthetic */ sy9 F0;
    public final /* synthetic */ uy9 G0;

    public iy9(uy9 uy9Var, sy9 sy9Var) {
        this.G0 = uy9Var;
        this.F0 = sy9Var;
    }

    @Override // tod
    public final boolean B() {
        uy9 uy9Var = this.G0;
        CharSequence q = uy9Var.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        uy9Var.o5(q);
        return true;
    }

    @Override // tod
    public final void C() {
        uy9 uy9Var = this.G0;
        CharSequence q = uy9Var.y3.q();
        if (q != null && q.length() > 0) {
            uy9Var.o5(q);
        }
        uy9Var.J2();
    }

    @Override // hod, tod
    public final void E() {
        super.E();
        this.F0.O();
    }

    @Override // tod
    public final void G() {
        this.G0.l4();
    }

    @Override // tod
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override // tod
    public final void J(float f, float f2) {
        uy9 uy9Var = this.G0;
        uy9Var.D3 = true;
        uy9Var.E3 = f;
        uy9Var.F3 = f2;
    }

    @Override // tod
    public final boolean i() {
        int size;
        uy9 uy9Var = this.G0;
        iy9 iy9Var = uy9Var.y3;
        ArrayList arrayList = uy9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && iy9Var.w() && iy9Var.p0 == 0 && iy9Var.q0 == 0 && iy9Var.r0 <= 0 && iy9Var.s0 == (size = arrayList.size() - 1)) {
            jn0 jn0Var = (jn0) arrayList.get(size);
            String l = q2a.n(jn0Var.b) ? s2a.l(q2a.i(jn0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (iy9Var.t0 == z2) {
                if (iy9Var.u0 >= (z2 ? l.length() : q2a.y(jn0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // tod
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // tod
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
