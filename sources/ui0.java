// default package

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ui0 implements xo8 {
    public boolean H;
    public boolean I;
    public a67 K;
    public gg3 M;
    public final byte b;
    public vi9 d;
    public int e;
    public uo8 f;
    public apb h;
    public byte n;
    public f1a r;
    public dt4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final dy3 c = new dy3(9, false);
    public long y = Long.MIN_VALUE;
    public cne J = cne.a;
    public long L = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public ui0(int i) {
        this.b = i;
    }

    public final int A(dy3 dy3Var, wb3 wb3Var, int i) {
        boolean z = (i & 1) != 0;
        f1a f1aVar = this.r;
        f1aVar.getClass();
        int p = f1aVar.p(dy3Var, wb3Var, i);
        if (p == -4) {
            if (wb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.H ? -4 : -3;
            }
            long j = wb3Var.e + this.w;
            wb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            dt4 dt4Var = (dt4) dy3Var.c;
            dt4Var.getClass();
            long j2 = dt4Var.y;
            if (j2 != Long.MAX_VALUE) {
                ct4 a = dt4Var.a();
                a.x = j2 + this.w;
                dy3Var.c = new dt4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(dt4[] dt4VarArr, f1a f1aVar, long j, long j2, a67 a67Var) {
        evh.q(!this.H);
        this.r = f1aVar;
        this.K = a67Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = dt4VarArr;
        this.w = j2;
        y(dt4VarArr, j, j2, a67Var);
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
        f1a f1aVar = this.r;
        f1aVar.getClass();
        return f1aVar.o(j - this.w);
    }

    public int G(dt4 dt4Var) {
        String str = dt4Var.t;
        String str2 = FfmpegLibrary.a;
        return !sm7.m(str) ? g59.b(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? g59.b(1, 0, 0, 0) : dt4Var.X != 0 ? g59.b(2, 0, 0, 0) : yv7.V1;
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        a67 a67Var;
        if (this.J.p() || (a67Var = this.K) == null) {
            this.L = -9223372036854775807L;
            return;
        }
        int b = this.J.b(a67Var.a);
        if (b == -1) {
            this.L = -9223372036854775807L;
            return;
        }
        this.L = this.J.f(b, new zme(), false).d;
        int i = a67Var.b;
        if (i != -1) {
            this.L = fa.c.a(i).e[a67Var.c];
            return;
        }
        int i2 = a67Var.e;
        if (i2 != -1) {
            fa.c.a(i2).getClass();
            this.L = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n94 e(Throwable th, dt4 dt4Var, boolean z, int i) {
        int i2;
        if (dt4Var != null && !this.I) {
            this.I = true;
            try {
                i2 = G(dt4Var) & 7;
            } catch (n94 unused) {
            } finally {
                this.I = false;
            }
            return new n94(1, th, i, i(), this.e, dt4Var, dt4Var != null ? 4 : i2, this.K, z);
        }
        i2 = 4;
        return new n94(1, th, i, i(), this.e, dt4Var, dt4Var != null ? 4 : i2, this.K, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (m() || l()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public ct6 h() {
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
        f1a f1aVar = this.r;
        f1aVar.getClass();
        return f1aVar.d();
    }

    public final void u() {
        gg3 gg3Var;
        synchronized (this.a) {
            gg3Var = this.M;
        }
        if (gg3Var != null) {
            gg3Var.g.getClass();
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

    @Override // xo8
    public void d(int i, Object obj) {
    }

    public void q(boolean z, boolean z2) {
    }

    public void r(long j, boolean z, boolean z2) {
    }

    public void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
    }
}
