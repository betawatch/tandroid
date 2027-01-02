// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d08 implements ad1, q34 {
    public final /* synthetic */ j8b a;

    public /* synthetic */ d08(j8b j8bVar) {
        this.a = j8bVar;
    }

    @Override // ad1
    public final long A() {
        s5b s5bVar = this.a.R1;
        if (s5bVar == null) {
            return 0L;
        }
        return (long) (s5bVar.a0 * s5bVar.h0);
    }

    @Override // ad1
    public final long D() {
        s5b s5bVar = this.a.R1;
        if (s5bVar == null) {
            return 0L;
        }
        return (long) (s5bVar.Z * s5bVar.h0);
    }

    @Override // ad1
    public final void E(gd1 gd1Var) {
        this.a.U(gd1Var);
    }

    @Override // ad1
    public final void O(long j) {
        m64 m64Var;
        u8b u8bVar = this.a.M1;
        if (u8bVar != null) {
            aof aofVar = u8bVar.e;
            if (aofVar == null || ((m64Var = aofVar.d) != null && m64Var.c0())) {
                u8bVar.m(j);
            }
        }
    }

    @Override // ad1
    public final void R(y34 y34Var) {
        this.a.v0(y34Var);
    }

    @Override // ad1
    public final void c(boolean z) {
        u8b u8bVar = this.a.M1;
        if (u8bVar != null) {
            u8bVar.x(-8713, z);
        }
    }

    @Override // ad1
    public final FrameLayout e() {
        return this.a.s1;
    }

    @Override // ad1
    public final ave i() {
        return this.a.m1;
    }

    @Override // ad1
    public final gd1 o() {
        j8b j8bVar = this.a;
        j8bVar.V1 = true;
        return j8bVar.Y();
    }

    @Override // ad1
    public final gd1 p() {
        m08 m08Var = this.a.v0;
        for (int i = 0; i < m08Var.getChildCount(); i++) {
            if (m08Var.getChildAt(i) instanceof gd1) {
                return (gd1) m08Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // ad1
    public final long s() {
        u8b u8bVar = this.a.M1;
        if (u8bVar != null) {
            return u8bVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // q34
    public final void t() {
        j8b j8bVar = this.a;
        j8bVar.x0(null, true);
        if (j8bVar.q0) {
            e9b e9bVar = j8bVar.k2;
            e9bVar.g1.f.l();
            e9bVar.l0(-1, false, true);
            j8bVar.q0 = false;
        }
        j8bVar.I0(false);
    }

    @Override // ad1
    public final FrameLayout w() {
        return this.a;
    }

    @Override // q34
    public final y34 y() {
        return this.a.n0;
    }
}
