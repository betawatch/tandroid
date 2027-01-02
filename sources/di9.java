// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class di9 extends fte {
    public final /* synthetic */ mi9 F0;
    public final /* synthetic */ ni9 G0;

    public di9(ni9 ni9Var, mi9 mi9Var) {
        this.G0 = ni9Var;
        this.F0 = mi9Var;
    }

    @Override // qte
    public final boolean B() {
        ni9 ni9Var = this.G0;
        CharSequence q = ni9Var.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        ni9Var.o5(q);
        return true;
    }

    @Override // qte
    public final void C() {
        ni9 ni9Var = this.G0;
        CharSequence q = ni9Var.y3.q();
        if (q != null && q.length() > 0) {
            ni9Var.o5(q);
        }
        ni9Var.J2();
    }

    @Override // fte, qte
    public final void E() {
        super.E();
        this.F0.l();
    }

    @Override // qte
    public final void G() {
        this.G0.l4();
    }

    @Override // qte
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override // qte
    public final void J(float f, float f2) {
        ni9 ni9Var = this.G0;
        ni9Var.D3 = true;
        ni9Var.E3 = f;
        ni9Var.F3 = f2;
    }

    @Override // qte
    public final boolean i() {
        int size;
        ni9 ni9Var = this.G0;
        di9 di9Var = ni9Var.y3;
        ArrayList arrayList = ni9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && di9Var.w() && di9Var.p0 == 0 && di9Var.q0 == 0 && di9Var.r0 <= 0 && di9Var.s0 == (size = arrayList.size() - 1)) {
            em0 em0Var = (em0) arrayList.get(size);
            String l = wl9.n(em0Var.b) ? gqg.l(wl9.h(em0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (di9Var.t0 == z2) {
                if (di9Var.u0 >= (z2 ? l.length() : wl9.y(em0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // qte
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // qte
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
