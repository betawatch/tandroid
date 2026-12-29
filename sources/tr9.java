// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class tr9 extends yje {
    public final /* synthetic */ ds9 F0;
    public final /* synthetic */ fs9 G0;

    public tr9(fs9 fs9Var, ds9 ds9Var) {
        this.G0 = fs9Var;
        this.F0 = ds9Var;
    }

    @Override // kke
    public final boolean B() {
        fs9 fs9Var = this.G0;
        CharSequence q = fs9Var.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        fs9Var.o5(q);
        return true;
    }

    @Override // kke
    public final void C() {
        fs9 fs9Var = this.G0;
        CharSequence q = fs9Var.y3.q();
        if (q != null && q.length() > 0) {
            fs9Var.o5(q);
        }
        fs9Var.J2();
    }

    @Override // yje, kke
    public final void E() {
        super.E();
        this.F0.w();
    }

    @Override // kke
    public final void G() {
        this.G0.l4();
    }

    @Override // kke
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override // kke
    public final void J(float f, float f2) {
        fs9 fs9Var = this.G0;
        fs9Var.D3 = true;
        fs9Var.E3 = f;
        fs9Var.F3 = f2;
    }

    @Override // kke
    public final boolean i() {
        int size;
        fs9 fs9Var = this.G0;
        tr9 tr9Var = fs9Var.y3;
        ArrayList arrayList = fs9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && tr9Var.w() && tr9Var.p0 == 0 && tr9Var.q0 == 0 && tr9Var.r0 <= 0 && tr9Var.s0 == (size = arrayList.size() - 1)) {
            nm0 nm0Var = (nm0) arrayList.get(size);
            String l = bw9.n(nm0Var.b) ? dw9.l(bw9.i(nm0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (tr9Var.t0 == z2) {
                if (tr9Var.u0 >= (z2 ? l.length() : bw9.y(nm0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // kke
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // kke
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
