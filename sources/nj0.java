// default package

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class nj0 implements hw8 {
    public boolean H;
    public boolean I;
    public jc7 K;
    public aj3 M;
    public final byte b;
    public br9 d;
    public int e;
    public ew8 f;
    public rzb h;
    public byte n;
    public v9a r;
    public bx4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final si4 c = new si4((byte) 5, false);
    public long y = Long.MIN_VALUE;
    public nud J = nud.a;
    public long L = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public nj0(int i) {
        this.b = i;
    }

    public final int A(si4 si4Var, se3 se3Var, int i) {
        boolean z = (i & 1) != 0;
        v9a v9aVar = this.r;
        v9aVar.getClass();
        int u = v9aVar.u(si4Var, se3Var, i);
        if (u == -4) {
            if (se3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.H ? -4 : -3;
            }
            long j = se3Var.e + this.w;
            se3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return u;
            }
        } else if (u == -5) {
            bx4 bx4Var = (bx4) si4Var.c;
            bx4Var.getClass();
            long j2 = bx4Var.y;
            if (j2 != Long.MAX_VALUE) {
                ax4 a = bx4Var.a();
                a.x = j2 + this.w;
                si4Var.c = new bx4(a);
            }
        }
        return u;
    }

    public abstract void B(long j, long j2);

    public final void C(bx4[] bx4VarArr, v9a v9aVar, long j, long j2, jc7 jc7Var) {
        v2h.q(!this.H);
        this.r = v9aVar;
        this.K = jc7Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = bx4VarArr;
        this.w = j2;
        y(bx4VarArr, j, j2, jc7Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.H = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            z2 = F(j) != 0;
        }
        s(j, z, z2);
    }

    public final int F(long j) {
        v9a v9aVar = this.r;
        v9aVar.getClass();
        return v9aVar.n(j - this.w);
    }

    public int G(bx4 bx4Var) {
        String str = bx4Var.t;
        String str2 = FfmpegLibrary.a;
        return !ht7.m(str) ? dd9.b(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? dd9.b(1, 0, 0, 0) : bx4Var.X != 0 ? dd9.b(2, 0, 0, 0) : q28.V1;
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        jc7 jc7Var;
        if (this.J.p() || (jc7Var = this.K) == null) {
            this.L = -9223372036854775807L;
            return;
        }
        int b = this.J.b(jc7Var.a);
        if (b == -1) {
            this.L = -9223372036854775807L;
            return;
        }
        this.L = this.J.f(b, new kud(), false).d;
        int i = jc7Var.b;
        if (i != -1) {
            this.L = ha.c.a(i).e[jc7Var.c];
            return;
        }
        int i2 = jc7Var.e;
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
    public final bd4 e(Throwable th, bx4 bx4Var, boolean z, int i) {
        int i2;
        if (bx4Var != null && !this.I) {
            this.I = true;
            try {
                i2 = G(bx4Var) & 7;
            } catch (bd4 unused) {
            } finally {
                this.I = false;
            }
            return new bd4(1, th, i, i(), this.e, bx4Var, bx4Var != null ? 4 : i2, this.K, z);
        }
        i2 = 4;
        return new bd4(1, th, i, i(), this.e, bx4Var, bx4Var != null ? 4 : i2, this.K, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (m() || l()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public mz6 h() {
        return null;
    }

    public String i() {
        return "FfmpegAudioRenderer";
    }

    public final boolean j() {
        return this.y == Long.MIN_VALUE;
    }

    public boolean l() {
        return j();
    }

    public boolean m() {
        return true;
    }

    public final boolean n() {
        if (j()) {
            return this.H;
        }
        v9a v9aVar = this.r;
        v9aVar.getClass();
        return v9aVar.j();
    }

    public final void u() {
        aj3 aj3Var;
        synchronized (this.a) {
            aj3Var = this.M;
        }
        if (aj3Var != null) {
            aj3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void p() {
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

    @Override // hw8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void s(long j, boolean z, boolean z2) {
    }

    public void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
    }
}
