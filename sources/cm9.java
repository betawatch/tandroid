// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cm9 extends ate {
    public final /* synthetic */ mm9 F0;
    public final /* synthetic */ om9 G0;

    public cm9(om9 om9Var, mm9 mm9Var) {
        this.G0 = om9Var;
        this.F0 = mm9Var;
    }

    @Override // mte
    public final boolean B() {
        om9 om9Var = this.G0;
        CharSequence q = om9Var.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        om9Var.o5(q);
        return true;
    }

    @Override // mte
    public final void C() {
        om9 om9Var = this.G0;
        CharSequence q = om9Var.y3.q();
        if (q != null && q.length() > 0) {
            om9Var.o5(q);
        }
        om9Var.J2();
    }

    @Override // ate, mte
    public final void E() {
        super.E();
        this.F0.w();
    }

    @Override // mte
    public final void G() {
        this.G0.l4();
    }

    @Override // mte
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override // mte
    public final void J(float f, float f2) {
        om9 om9Var = this.G0;
        om9Var.D3 = true;
        om9Var.E3 = f;
        om9Var.F3 = f2;
    }

    @Override // mte
    public final boolean i() {
        int size;
        om9 om9Var = this.G0;
        cm9 cm9Var = om9Var.y3;
        ArrayList arrayList = om9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && cm9Var.w() && cm9Var.p0 == 0 && cm9Var.q0 == 0 && cm9Var.r0 <= 0 && cm9Var.s0 == (size = arrayList.size() - 1)) {
            hm0 hm0Var = (hm0) arrayList.get(size);
            String l = cq9.n(hm0Var.b) ? eq9.l(cq9.i(hm0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (cm9Var.t0 == z2) {
                if (cm9Var.u0 >= (z2 ? l.length() : cq9.y(hm0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // mte
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // mte
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
