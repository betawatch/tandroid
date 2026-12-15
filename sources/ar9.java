// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ar9 extends jwb {
    public final /* synthetic */ kr9 F0;
    public final /* synthetic */ mr9 G0;

    public ar9(mr9 mr9Var, kr9 kr9Var) {
        this.G0 = mr9Var;
        this.F0 = kr9Var;
    }

    @Override // vwb
    public final boolean B() {
        mr9 mr9Var = this.G0;
        CharSequence q = mr9Var.w3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        mr9Var.m5(q);
        return true;
    }

    @Override // vwb
    public final void C() {
        mr9 mr9Var = this.G0;
        CharSequence q = mr9Var.w3.q();
        if (q != null && q.length() > 0) {
            mr9Var.m5(q);
        }
        mr9Var.H2();
    }

    @Override // jwb, vwb
    public final void E() {
        super.E();
        this.F0.n();
    }

    @Override // vwb
    public final void G() {
        this.G0.j4();
    }

    @Override // vwb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override // vwb
    public final void J(float f, float f2) {
        mr9 mr9Var = this.G0;
        mr9Var.B3 = true;
        mr9Var.C3 = f;
        mr9Var.D3 = f2;
    }

    @Override // vwb
    public final boolean i() {
        int size;
        mr9 mr9Var = this.G0;
        ar9 ar9Var = mr9Var.w3;
        ArrayList arrayList = mr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && ar9Var.w() && ar9Var.p0 == 0 && ar9Var.q0 == 0 && ar9Var.r0 <= 0 && ar9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            String l = jv9.n(wl0Var.b) ? lv9.l(jv9.h(wl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (ar9Var.t0 == z2) {
                if (ar9Var.u0 >= (z2 ? l.length() : jv9.y(wl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // vwb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // vwb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
