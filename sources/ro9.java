// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ro9 extends mtb {
    public final /* synthetic */ bp9 F0;
    public final /* synthetic */ dp9 G0;

    public ro9(dp9 dp9Var, bp9 bp9Var) {
        this.G0 = dp9Var;
        this.F0 = bp9Var;
    }

    @Override // ytb
    public final boolean B() {
        dp9 dp9Var = this.G0;
        CharSequence q = dp9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        dp9Var.l5(q);
        return true;
    }

    @Override // ytb
    public final void C() {
        dp9 dp9Var = this.G0;
        CharSequence q = dp9Var.v3.q();
        if (q != null && q.length() > 0) {
            dp9Var.l5(q);
        }
        dp9Var.G2();
    }

    @Override // mtb, ytb
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override // ytb
    public final void G() {
        this.G0.i4();
    }

    @Override // ytb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.b5();
    }

    @Override // ytb
    public final void J(float f, float f2) {
        dp9 dp9Var = this.G0;
        dp9Var.A3 = true;
        dp9Var.B3 = f;
        dp9Var.C3 = f2;
    }

    @Override // ytb
    public final boolean i() {
        int size;
        dp9 dp9Var = this.G0;
        ro9 ro9Var = dp9Var.v3;
        ArrayList arrayList = dp9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && ro9Var.w() && ro9Var.p0 == 0 && ro9Var.q0 == 0 && ro9Var.r0 <= 0 && ro9Var.s0 == (size = arrayList.size() - 1)) {
            kl0 kl0Var = (kl0) arrayList.get(size);
            String l = zs9.n(kl0Var.b) ? bt9.l(zs9.h(kl0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (ro9Var.t0 == z2) {
                if (ro9Var.u0 >= (z2 ? l.length() : zs9.y(kl0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // ytb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // ytb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
