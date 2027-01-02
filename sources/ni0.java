// default package

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ni0 implements bj8 {
    public boolean H;
    public boolean I;
    public c17 K;
    public md3 M;
    public final byte b;
    public kb9 d;
    public int e;
    public yi8 f;
    public peb h;
    public byte n;
    public ss9 r;
    public wo4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final nf3 c = new nf3((byte) 12, false);
    public long y = Long.MIN_VALUE;
    public dze J = dze.a;
    public long L = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public ni0(int i) {
        this.b = i;
    }

    public final int A(nf3 nf3Var, d93 d93Var, int i) {
        boolean z = (i & 1) != 0;
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        int o = ss9Var.o(nf3Var, d93Var, i);
        if (o == -4) {
            if (d93Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.H ? -4 : -3;
            }
            long j = d93Var.e + this.w;
            d93Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return o;
            }
        } else if (o == -5) {
            wo4 wo4Var = (wo4) nf3Var.c;
            wo4Var.getClass();
            long j2 = wo4Var.y;
            if (j2 != Long.MAX_VALUE) {
                vo4 a = wo4Var.a();
                a.x = j2 + this.w;
                nf3Var.c = new wo4(a);
            }
        }
        return o;
    }

    public abstract void B(long j, long j2);

    public final void C(wo4[] wo4VarArr, ss9 ss9Var, long j, long j2, c17 c17Var) {
        d7i.q(!this.H);
        this.r = ss9Var;
        this.K = c17Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = wo4VarArr;
        this.w = j2;
        y(wo4VarArr, j, j2, c17Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.H = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            z2 = F(j) != 0;
        }
        q(j, z, z2);
    }

    public final int F(long j) {
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        return ss9Var.n(j - this.w);
    }

    public int G(wo4 wo4Var) {
        String str = wo4Var.t;
        String str2 = FfmpegLibrary.a;
        return !ch7.m(str) ? s98.b(0, 0, 0, 0) : !FfmpegLibrary.d(str) ? s98.b(1, 0, 0, 0) : wo4Var.X != 0 ? s98.b(2, 0, 0, 0) : jq7.V1;
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        c17 c17Var;
        if (this.J.p() || (c17Var = this.K) == null) {
            this.L = -9223372036854775807L;
            return;
        }
        int b = this.J.b(c17Var.a);
        if (b == -1) {
            this.L = -9223372036854775807L;
            return;
        }
        this.L = this.J.f(b, new aze(), false).d;
        int i = c17Var.b;
        if (i != -1) {
            this.L = ha.c.a(i).e[c17Var.c];
            return;
        }
        int i2 = c17Var.e;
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
    public final v54 d(Throwable th, wo4 wo4Var, boolean z, int i) {
        int i2;
        if (wo4Var != null && !this.I) {
            this.I = true;
            try {
                i2 = G(wo4Var) & 7;
            } catch (v54 unused) {
            } finally {
                this.I = false;
            }
            return new v54(1, th, i, j(), this.e, wo4Var, wo4Var != null ? 4 : i2, this.K, z);
        }
        i2 = 4;
        return new v54(1, th, i, j(), this.e, wo4Var, wo4Var != null ? 4 : i2, this.K, z);
    }

    public long h(long j, long j2) {
        if (this.n == 1) {
            return (m() || l()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public go6 i() {
        return null;
    }

    public String j() {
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
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        return ss9Var.j();
    }

    public final void u() {
        md3 md3Var;
        synchronized (this.a) {
            md3Var = this.M;
        }
        if (md3Var != null) {
            md3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void o() {
    }

    public void s() {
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

    @Override // bj8
    public void c(int i, Object obj) {
    }

    public void p(boolean z, boolean z2) {
    }

    public void q(long j, boolean z, boolean z2) {
    }

    public void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
    }
}
