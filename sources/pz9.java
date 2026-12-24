// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pz9 extends m6c {
    public final /* synthetic */ zz9 F0;
    public final /* synthetic */ b0a G0;

    public pz9(b0a b0aVar, zz9 zz9Var) {
        this.G0 = b0aVar;
        this.F0 = zz9Var;
    }

    @Override // y6c
    public final boolean B() {
        b0a b0aVar = this.G0;
        CharSequence q = b0aVar.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        b0aVar.n5(q);
        return true;
    }

    @Override // y6c
    public final void C() {
        b0a b0aVar = this.G0;
        CharSequence q = b0aVar.y3.q();
        if (q != null && q.length() > 0) {
            b0aVar.n5(q);
        }
        b0aVar.I2();
    }

    @Override // m6c, y6c
    public final void E() {
        super.E();
        this.F0.y();
    }

    @Override // y6c
    public final void G() {
        this.G0.k4();
    }

    @Override // y6c
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.d5();
    }

    @Override // y6c
    public final void J(float f, float f2) {
        b0a b0aVar = this.G0;
        b0aVar.D3 = true;
        b0aVar.E3 = f;
        b0aVar.F3 = f2;
    }

    @Override // y6c
    public final boolean i() {
        int size;
        b0a b0aVar = this.G0;
        pz9 pz9Var = b0aVar.y3;
        ArrayList arrayList = b0aVar.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && pz9Var.w() && pz9Var.p0 == 0 && pz9Var.q0 == 0 && pz9Var.r0 <= 0 && pz9Var.s0 == (size = arrayList.size() - 1)) {
            nn0 nn0Var = (nn0) arrayList.get(size);
            String l = w3a.n(nn0Var.b) ? y3a.l(w3a.i(nn0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (pz9Var.t0 == z2) {
                if (pz9Var.u0 >= (z2 ? l.length() : w3a.y(nn0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // y6c
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // y6c
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
