// default package

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class qj0 implements mx8 {
    public boolean H;
    public boolean I;
    public fd7 K;
    public kj3 M;
    public final byte b;
    public gs9 d;
    public int e;
    public jx8 f;
    public f1c h;
    public byte n;
    public cba r;
    public ix4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final aj4 c = new aj4((byte) 5, false);
    public long y = Long.MIN_VALUE;
    public wcc J = wcc.a;
    public long L = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public qj0(int i) {
        this.b = i;
    }

    public final int A(aj4 aj4Var, bf3 bf3Var, int i) {
        boolean z = (i & 1) != 0;
        cba cbaVar = this.r;
        cbaVar.getClass();
        int r = cbaVar.r(aj4Var, bf3Var, i);
        if (r == -4) {
            if (bf3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.H ? -4 : -3;
            }
            long j = bf3Var.e + this.w;
            bf3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return r;
            }
        } else if (r == -5) {
            ix4 ix4Var = (ix4) aj4Var.c;
            ix4Var.getClass();
            long j2 = ix4Var.y;
            if (j2 != Long.MAX_VALUE) {
                hx4 a = ix4Var.a();
                a.x = j2 + this.w;
                aj4Var.c = new ix4(a);
            }
        }
        return r;
    }

    public abstract void B(long j, long j2);

    public final void C(ix4[] ix4VarArr, cba cbaVar, long j, long j2, fd7 fd7Var) {
        alf.q(!this.H);
        this.r = cbaVar;
        this.K = fd7Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = ix4VarArr;
        this.w = j2;
        y(ix4VarArr, j, j2, fd7Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.H = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            z2 = F(j) != 0;
        }
        r(j, z, z2);
    }

    public final int F(long j) {
        cba cbaVar = this.r;
        cbaVar.getClass();
        return cbaVar.o(j - this.w);
    }

    public int G(ix4 ix4Var) {
        String str = ix4Var.t;
        String str2 = FfmpegLibrary.a;
        return !zt7.m(str) ? dg9.b(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? dg9.b(1, 0, 0, 0) : ix4Var.X != 0 ? dg9.b(2, 0, 0, 0) : j38.V1;
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        fd7 fd7Var;
        if (this.J.p() || (fd7Var = this.K) == null) {
            this.L = -9223372036854775807L;
            return;
        }
        int b = this.J.b(fd7Var.a);
        if (b == -1) {
            this.L = -9223372036854775807L;
            return;
        }
        this.L = this.J.f(b, new tcc(), false).d;
        int i = fd7Var.b;
        if (i != -1) {
            this.L = ha.c.a(i).e[fd7Var.c];
            return;
        }
        int i2 = fd7Var.e;
        if (i2 != -1) {
            ha.c.a(i2).getClass();
            this.L = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jd4 e(Throwable th, ix4 ix4Var, boolean z, int i) {
        int i2;
        if (ix4Var != null && !this.I) {
            this.I = true;
            try {
                i2 = G(ix4Var) & 7;
            } catch (jd4 unused) {
            } finally {
                this.I = false;
            }
            return new jd4(1, th, i, i(), this.e, ix4Var, ix4Var != null ? 4 : i2, this.K, z);
        }
        i2 = 4;
        return new jd4(1, th, i, i(), this.e, ix4Var, ix4Var != null ? 4 : i2, this.K, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (m() || l()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public i07 h() {
        return null;
    }

    public String i() {
        return "FfmpegAudioRenderer";
    }

    public final boolean k() {
        return this.y == Long.MIN_VALUE;
    }

    public boolean l() {
        return k();
    }

    public boolean m() {
        return true;
    }

    public final boolean n() {
        if (k()) {
            return this.H;
        }
        cba cbaVar = this.r;
        cbaVar.getClass();
        return cbaVar.j();
    }

    public final void u() {
        kj3 kj3Var;
        synchronized (this.a) {
            kj3Var = this.M;
        }
        if (kj3Var != null) {
            kj3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void o() {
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

    @Override // mx8
    public void d(int i, Object obj) {
    }

    public void q(boolean z, boolean z2) {
    }

    public void r(long j, boolean z, boolean z2) {
    }

    public void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
    }
}
