// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ei0 implements fp8 {
    public boolean E;
    public boolean F;
    public z57 H;
    public hg3 J;
    public final byte b;
    public pj9 d;
    public int e;
    public cp8 f;
    public wqb h;
    public byte n;
    public x1a r;
    public hs4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final qq4 c = new qq4((byte) 2);
    public long y = Long.MIN_VALUE;
    public h2c G = h2c.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public ei0(int i) {
        this.b = i;
    }

    public final int A(qq4 qq4Var, nc3 nc3Var, int i) {
        boolean z = (i & 1) != 0;
        x1a x1aVar = this.r;
        x1aVar.getClass();
        int t = x1aVar.t(qq4Var, nc3Var, i);
        if (t == -4) {
            if (nc3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = nc3Var.e + this.w;
            nc3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return t;
            }
        } else if (t == -5) {
            hs4 hs4Var = (hs4) qq4Var.c;
            hs4Var.getClass();
            long j2 = hs4Var.y;
            if (j2 != Long.MAX_VALUE) {
                gs4 a = hs4Var.a();
                a.x = j2 + this.w;
                qq4Var.c = new hs4(a);
            }
        }
        return t;
    }

    public abstract void B(long j, long j2);

    public final void C(hs4[] hs4VarArr, x1a x1aVar, long j, long j2, z57 z57Var) {
        k7f.p(!this.E);
        this.r = x1aVar;
        this.H = z57Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = hs4VarArr;
        this.w = j2;
        y(hs4VarArr, j, j2, z57Var);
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
        x1a x1aVar = this.r;
        x1aVar.getClass();
        return x1aVar.o(j - this.w);
    }

    public int G(hs4 hs4Var) {
        return "application/x-camera-motion".equals(hs4Var.t) ? d37.a(4, 0, 0, 0) : d37.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        z57 z57Var;
        if (this.G.p() || (z57Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(z57Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new e2c(), false).d;
        int i = z57Var.b;
        if (i != -1) {
            this.I = ha.c.a(i).e[z57Var.c];
            return;
        }
        int i2 = z57Var.e;
        if (i2 != -1) {
            ha.c.a(i2).getClass();
            this.I = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c94 h(Throwable th, hs4 hs4Var, boolean z, int i) {
        int i2;
        if (hs4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(hs4Var) & 7;
            } catch (c94 unused) {
            } finally {
                this.F = false;
            }
            return new c94(1, th, i, l(), this.e, hs4Var, hs4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new c94(1, th, i, l(), this.e, hs4Var, hs4Var != null ? 4 : i2, this.H, z);
    }

    public long j(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public zs6 k() {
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
        x1a x1aVar = this.r;
        x1aVar.getClass();
        return x1aVar.j();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        hg3 hg3Var;
        synchronized (this.a) {
            hg3Var = this.J;
        }
        if (hg3Var != null) {
            hg3Var.g.getClass();
        }
    }

    public void i() {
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

    @Override // fp8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
    }
}
