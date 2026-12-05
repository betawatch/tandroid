// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class th0 implements ym8 {
    public boolean E;
    public boolean F;
    public d47 H;
    public lf3 J;
    public final byte b;
    public fh9 d;
    public int e;
    public vm8 f;
    public eob h;
    public byte n;
    public rz9 r;
    public mr4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final nm4 c = new nm4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public nzb G = nzb.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public th0(int i) {
        this.b = i;
    }

    public final int A(nm4 nm4Var, rb3 rb3Var, int i) {
        boolean z = (i & 1) != 0;
        rz9 rz9Var = this.r;
        rz9Var.getClass();
        int p = rz9Var.p(nm4Var, rb3Var, i);
        if (p == -4) {
            if (rb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = rb3Var.e + this.w;
            rb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            mr4 mr4Var = (mr4) nm4Var.c;
            mr4Var.getClass();
            long j2 = mr4Var.y;
            if (j2 != Long.MAX_VALUE) {
                lr4 a = mr4Var.a();
                a.x = j2 + this.w;
                nm4Var.c = new mr4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(mr4[] mr4VarArr, rz9 rz9Var, long j, long j2, d47 d47Var) {
        q4f.p(!this.E);
        this.r = rz9Var;
        this.H = d47Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = mr4VarArr;
        this.w = j2;
        y(mr4VarArr, j, j2, d47Var);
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
        rz9 rz9Var = this.r;
        rz9Var.getClass();
        return rz9Var.m(j - this.w);
    }

    public int G(mr4 mr4Var) {
        return "application/x-camera-motion".equals(mr4Var.t) ? wx6.a(4, 0, 0, 0) : wx6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        d47 d47Var;
        if (this.G.p() || (d47Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(d47Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new kzb(), false).d;
        int i = d47Var.b;
        if (i != -1) {
            this.I = ea.c.a(i).e[d47Var.c];
            return;
        }
        int i2 = d47Var.e;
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
    public final f84 e(Throwable th, mr4 mr4Var, boolean z, int i) {
        int i2;
        if (mr4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(mr4Var) & 7;
            } catch (f84 unused) {
            } finally {
                this.F = false;
            }
            return new f84(1, th, i, l(), this.e, mr4Var, mr4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new f84(1, th, i, l(), this.e, mr4Var, mr4Var != null ? 4 : i2, this.H, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public sq6 h() {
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
        rz9 rz9Var = this.r;
        rz9Var.getClass();
        return rz9Var.i();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        lf3 lf3Var;
        synchronized (this.a) {
            lf3Var = this.J;
        }
        if (lf3Var != null) {
            lf3Var.g.getClass();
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

    @Override // ym8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
    }
}
