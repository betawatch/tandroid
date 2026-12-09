// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class di0 implements mo8 {
    public boolean E;
    public boolean F;
    public n57 H;
    public vf3 J;
    public final byte b;
    public ti9 d;
    public int e;
    public jo8 f;
    public ipb h;
    public byte n;
    public x0a r;
    public ur4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final dq4 c = new dq4((byte) 2);
    public long y = Long.MIN_VALUE;
    public o0c G = o0c.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public di0(int i) {
        this.b = i;
    }

    public final int A(dq4 dq4Var, bc3 bc3Var, int i) {
        boolean z = (i & 1) != 0;
        x0a x0aVar = this.r;
        x0aVar.getClass();
        int o = x0aVar.o(dq4Var, bc3Var, i);
        if (o == -4) {
            if (bc3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = bc3Var.e + this.w;
            bc3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return o;
            }
        } else if (o == -5) {
            ur4 ur4Var = (ur4) dq4Var.c;
            ur4Var.getClass();
            long j2 = ur4Var.y;
            if (j2 != Long.MAX_VALUE) {
                tr4 a = ur4Var.a();
                a.x = j2 + this.w;
                dq4Var.c = new ur4(a);
            }
        }
        return o;
    }

    public abstract void B(long j, long j2);

    public final void C(ur4[] ur4VarArr, x0a x0aVar, long j, long j2, n57 n57Var) {
        p5f.p(!this.E);
        this.r = x0aVar;
        this.H = n57Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = ur4VarArr;
        this.w = j2;
        y(ur4VarArr, j, j2, n57Var);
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
        x0a x0aVar = this.r;
        x0aVar.getClass();
        return x0aVar.n(j - this.w);
    }

    public int G(ur4 ur4Var) {
        return "application/x-camera-motion".equals(ur4Var.t) ? j07.a(4, 0, 0, 0) : j07.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        n57 n57Var;
        if (this.G.p() || (n57Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(n57Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new l0c(), false).d;
        int i = n57Var.b;
        if (i != -1) {
            this.I = ga.c.a(i).e[n57Var.c];
            return;
        }
        int i2 = n57Var.e;
        if (i2 != -1) {
            ga.c.a(i2).getClass();
            this.I = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n84 e(Throwable th, ur4 ur4Var, boolean z, int i) {
        int i2;
        if (ur4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(ur4Var) & 7;
            } catch (n84 unused) {
            } finally {
                this.F = false;
            }
            return new n84(1, th, i, i(), this.e, ur4Var, ur4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new n84(1, th, i, i(), this.e, ur4Var, ur4Var != null ? 4 : i2, this.H, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public ds6 h() {
        return null;
    }

    public String i() {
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
        x0a x0aVar = this.r;
        x0aVar.getClass();
        return x0aVar.j();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        vf3 vf3Var;
        synchronized (this.a) {
            vf3Var = this.J;
        }
        if (vf3Var != null) {
            vf3Var.g.getClass();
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

    @Override // mo8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
    }
}
