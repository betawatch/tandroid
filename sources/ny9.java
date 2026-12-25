// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ny9 extends f5c {
    public final /* synthetic */ yy9 F0;
    public final /* synthetic */ az9 G0;

    public ny9(az9 az9Var, yy9 yy9Var) {
        this.G0 = az9Var;
        this.F0 = yy9Var;
    }

    @Override // r5c
    public final boolean B() {
        az9 az9Var = this.G0;
        CharSequence q = az9Var.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        az9Var.o5(q);
        return true;
    }

    @Override // r5c
    public final void C() {
        az9 az9Var = this.G0;
        CharSequence q = az9Var.y3.q();
        if (q != null && q.length() > 0) {
            az9Var.o5(q);
        }
        az9Var.J2();
    }

    @Override // f5c, r5c
    public final void E() {
        super.E();
        this.F0.y();
    }

    @Override // r5c
    public final void G() {
        this.G0.l4();
    }

    @Override // r5c
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override // r5c
    public final void J(float f, float f2) {
        az9 az9Var = this.G0;
        az9Var.D3 = true;
        az9Var.E3 = f;
        az9Var.F3 = f2;
    }

    @Override // r5c
    public final boolean i() {
        int size;
        az9 az9Var = this.G0;
        ny9 ny9Var = az9Var.y3;
        ArrayList arrayList = az9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && ny9Var.w() && ny9Var.p0 == 0 && ny9Var.q0 == 0 && ny9Var.r0 <= 0 && ny9Var.s0 == (size = arrayList.size() - 1)) {
            mn0 mn0Var = (mn0) arrayList.get(size);
            String l = v2a.n(mn0Var.b) ? x2a.l(v2a.i(mn0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (ny9Var.t0 == z2) {
                if (ny9Var.u0 >= (z2 ? l.length() : v2a.y(mn0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // r5c
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // r5c
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
