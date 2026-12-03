// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class th0 implements rl8 {
    public boolean E;
    public boolean F;
    public t37 H;
    public mf3 J;
    public final byte b;
    public ag9 d;
    public int e;
    public ol8 f;
    public rmb h;
    public byte n;
    public ky9 r;
    public er4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final em4 c = new em4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public wxb G = wxb.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public th0(int i) {
        this.b = i;
    }

    public final int A(em4 em4Var, sb3 sb3Var, int i) {
        boolean z = (i & 1) != 0;
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        int p = ky9Var.p(em4Var, sb3Var, i);
        if (p == -4) {
            if (sb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = sb3Var.e + this.w;
            sb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            er4 er4Var = (er4) em4Var.c;
            er4Var.getClass();
            long j2 = er4Var.y;
            if (j2 != Long.MAX_VALUE) {
                dr4 a = er4Var.a();
                a.x = j2 + this.w;
                em4Var.c = new er4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(er4[] er4VarArr, ky9 ky9Var, long j, long j2, t37 t37Var) {
        v2f.p(!this.E);
        this.r = ky9Var;
        this.H = t37Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = er4VarArr;
        this.w = j2;
        y(er4VarArr, j, j2, t37Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.E = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            z2 = F(j) != 0;
        }
        s(j, z, z2);
    }

    public final int F(long j) {
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        return ky9Var.m(j - this.w);
    }

    public int G(er4 er4Var) {
        return "application/x-camera-motion".equals(er4Var.t) ? x07.a(4, 0, 0, 0) : x07.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        t37 t37Var;
        if (this.G.p() || (t37Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(t37Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new txb(), false).d;
        int i = t37Var.b;
        if (i != -1) {
            this.I = ea.c.a(i).e[t37Var.c];
            return;
        }
        int i2 = t37Var.e;
        if (i2 != -1) {
            ea.c.a(i2).getClass();
            this.I = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g84 e(Throwable th, er4 er4Var, boolean z, int i) {
        int i2;
        if (er4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(er4Var) & 7;
            } catch (g84 unused) {
            } finally {
                this.F = false;
            }
            return new g84(1, th, i, l(), this.e, er4Var, er4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new g84(1, th, i, l(), this.e, er4Var, er4Var != null ? 4 : i2, this.H, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public hq6 h() {
        return null;
    }

    public String l() {
        return "CameraMotionRenderer";
    }

    public final boolean m() {
        return this.y == Long.MIN_VALUE;
    }

    public boolean n() {
        return m();
    }

    public boolean o() {
        return true;
    }

    public final boolean p() {
        if (m()) {
            return this.E;
        }
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        return ky9Var.i();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        mf3 mf3Var;
        synchronized (this.a) {
            mf3Var = this.J;
        }
        if (mf3Var != null) {
            mf3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void t() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x() {
    }

    public void z() {
    }

    public void E(float f, float f2) {
    }

    @Override // rl8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
    }
}
