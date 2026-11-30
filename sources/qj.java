// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qj implements p84 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final cp3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public r84 l;
    public v5c m;
    public v5c n;
    public r2a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = egc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public qj(int i) {
        this.b = i;
        cp3 cp3Var = new cp3();
        this.c = cp3Var;
        this.n = cp3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        long j;
        int g;
        r2a r2aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = egc.a;
        if (((ob3) q84Var).d == 0 && !h((ob3) q84Var)) {
            throw l18.a("Could not find AMR header.", null);
        }
        if (!this.r) {
            this.r = true;
            if (this.d) {
                i3 = t[8];
                str2 = "audio/amr-wb";
                i4 = 16000;
                str = "audio/amr-wb";
            } else {
                i3 = s[7];
                i4 = 8000;
                str = "audio/amr";
                str2 = "audio/3gpp";
            }
            v5c v5cVar = this.m;
            mp4 mp4Var = new mp4();
            mp4Var.r = oi7.n(str);
            mp4Var.s = oi7.n(str2);
            mp4Var.t = i3;
            mp4Var.M = 1;
            mp4Var.O = i4;
            irb.w(mp4Var, v5cVar);
        }
        if (this.g == 0) {
            try {
                g = g((ob3) q84Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((ob3) q84Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                r2aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (r2aVar instanceof or5) {
                or5 or5Var = (or5) r2aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((ob3) q84Var).d + g;
                ed edVar = or5Var.b;
                int i6 = edVar.b;
                if (i6 == 0 || j2 - edVar.h0(i6 - 1) >= 100000) {
                    or5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(q84Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((ob3) q84Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new or5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new qc0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            st2 st2Var = new st2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = st2Var;
                            this.m.d(st2Var.f);
                        }
                        r2a r2aVar2 = this.o;
                        if (r2aVar2 != null) {
                            this.l.m0(r2aVar2);
                        }
                    }
                    if (i == -1) {
                        r2a r2aVar3 = this.o;
                        if (r2aVar3 instanceof or5) {
                            long j5 = this.k + this.e;
                            ((or5) r2aVar3).c = j5;
                            this.l.m0(r2aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((ob3) q84Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(q84Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((ob3) q84Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        return h((ob3) q84Var);
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        r2a r2aVar = this.o;
        if (!(r2aVar instanceof or5)) {
            if (j == 0 || !(r2aVar instanceof st2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((st2) r2aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        or5 or5Var = (or5) r2aVar;
        ed edVar = or5Var.b;
        long h0 = edVar.b == 0 ? -9223372036854775807L : edVar.h0(egc.c(or5Var.a, j));
        this.k = h0;
        if (Math.abs(this.q - h0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.l = r84Var;
        v5c e0 = r84Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        r84Var.C();
    }

    public final int g(ob3 ob3Var) {
        boolean z;
        ob3Var.f = 0;
        byte[] bArr = this.a;
        ob3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw l18.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw l18.a(sb.toString(), null);
    }

    public final boolean h(ob3 ob3Var) {
        ob3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ob3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ob3Var.m(bArr.length, false);
            return true;
        }
        ob3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ob3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ob3Var.m(bArr3.length, false);
        return true;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
