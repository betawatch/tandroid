// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cp9 extends ttb {
    public final /* synthetic */ mp9 F0;
    public final /* synthetic */ op9 G0;

    public cp9(op9 op9Var, mp9 mp9Var) {
        this.G0 = op9Var;
        this.F0 = mp9Var;
    }

    @Override // fub
    public final boolean B() {
        op9 op9Var = this.G0;
        CharSequence q = op9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        op9Var.m5(q);
        return true;
    }

    @Override // fub
    public final void C() {
        op9 op9Var = this.G0;
        CharSequence q = op9Var.w3.q();
        if (q != null && q.length() > 0) {
            op9Var.m5(q);
        }
        op9Var.H2();
    }

    @Override // ttb, fub
    public final void E() {
        super.E();
        this.F0.e();
    }

    @Override // fub
    public final void G() {
        this.G0.j4();
    }

    @Override // fub
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // fub
    public final void J(float f, float f2) {
        op9 op9Var = this.G0;
        op9Var.B3 = true;
        op9Var.C3 = f;
        op9Var.D3 = f2;
    }

    @Override // fub
    public final boolean i() {
        int size;
        op9 op9Var = this.G0;
        cp9 cp9Var = op9Var.w3;
        ArrayList arrayList = op9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && cp9Var.w() && cp9Var.p0 == 0 && cp9Var.q0 == 0 && cp9Var.r0 <= 0 && cp9Var.s0 == (size = arrayList.size() - 1)) {
            ql0 ql0Var = (ql0) arrayList.get(size);
            String l = kt9.n(ql0Var.b) ? mt9.l(kt9.h(ql0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (cp9Var.t0 == z2) {
                if (cp9Var.u0 >= (z2 ? l.length() : kt9.y(ql0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // fub
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // fub
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
