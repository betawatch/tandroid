// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sl9 extends ypb {
    public final /* synthetic */ cm9 F0;
    public final /* synthetic */ em9 G0;

    public sl9(em9 em9Var, cm9 cm9Var) {
        this.G0 = em9Var;
        this.F0 = cm9Var;
    }

    @Override // kqb
    public final boolean B() {
        em9 em9Var = this.G0;
        CharSequence q = em9Var.v3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        em9Var.i5(q);
        return true;
    }

    @Override // kqb
    public final void C() {
        em9 em9Var = this.G0;
        CharSequence q = em9Var.v3.q();
        if (q != null && q.length() > 0) {
            em9Var.i5(q);
        }
        em9Var.D2();
    }

    @Override // ypb, kqb
    public final void E() {
        super.E();
        this.F0.i();
    }

    @Override // kqb
    public final void G() {
        this.G0.f4();
    }

    @Override // kqb
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.Y4();
    }

    @Override // kqb
    public final void J(float f, float f2) {
        em9 em9Var = this.G0;
        em9Var.A3 = true;
        em9Var.B3 = f;
        em9Var.C3 = f2;
    }

    @Override // kqb
    public final boolean i() {
        int size;
        em9 em9Var = this.G0;
        sl9 sl9Var = em9Var.v3;
        ArrayList arrayList = em9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && sl9Var.w() && sl9Var.p0 == 0 && sl9Var.q0 == 0 && sl9Var.r0 <= 0 && sl9Var.s0 == (size = arrayList.size() - 1)) {
            mk0 mk0Var = (mk0) arrayList.get(size);
            String l = aq9.n(mk0Var.b) ? cq9.l(aq9.h(mk0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (sl9Var.t0 == z2) {
                if (sl9Var.u0 >= (z2 ? l.length() : aq9.y(mk0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // kqb
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // kqb
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
