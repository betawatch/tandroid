// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jl implements mf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final fv3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public of4 l;
    public z5e m;
    public z5e n;
    public aha o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ghe.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public jl(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        fv3 fv3Var = new fv3();
        this.c = fv3Var;
        this.n = fv3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        long j;
        int g;
        aha ahaVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = ghe.a;
        if (((pg3) nf4Var).d == 0 && !h((pg3) nf4Var)) {
            throw we8.a("Could not find AMR header.", null);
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
            z5e z5eVar = this.m;
            bx4 bx4Var = new bx4();
            bx4Var.r = vt7.n(str);
            bx4Var.s = vt7.n(str2);
            bx4Var.t = i3;
            bx4Var.M = 1;
            bx4Var.O = i4;
            ayb.t(bx4Var, z5eVar);
        }
        if (this.g == 0) {
            try {
                g = g((pg3) nf4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((pg3) nf4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                ahaVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (ahaVar instanceof r16) {
                r16 r16Var = (r16) ahaVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((pg3) nf4Var).d + g;
                re reVar = r16Var.b;
                int i6 = reVar.b;
                if (i6 == 0 || j2 - reVar.n0(i6 - 1) >= 100000) {
                    r16Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(nf4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((pg3) nf4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new r16(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new if0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            zx2 zx2Var = new zx2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = zx2Var;
                            this.m.d(zx2Var.f);
                        }
                        aha ahaVar2 = this.o;
                        if (ahaVar2 != null) {
                            this.l.F0(ahaVar2);
                        }
                    }
                    if (i == -1) {
                        aha ahaVar3 = this.o;
                        if (ahaVar3 instanceof r16) {
                            long j5 = this.k + this.e;
                            ((r16) ahaVar3).c = j5;
                            this.l.F0(ahaVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((pg3) nf4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(nf4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((pg3) nf4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        return h((pg3) nf4Var);
    }

    @Override // mf4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        aha ahaVar = this.o;
        if (!(ahaVar instanceof r16)) {
            if (j == 0 || !(ahaVar instanceof zx2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((zx2) ahaVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        r16 r16Var = (r16) ahaVar;
        re reVar = r16Var.b;
        long n0 = reVar.b == 0 ? -9223372036854775807L : reVar.n0(ghe.c(r16Var.a, j));
        this.k = n0;
        if (Math.abs(this.q - n0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.l = of4Var;
        z5e E0 = of4Var.E0(0, 1);
        this.m = E0;
        this.n = E0;
        of4Var.S();
    }

    public final int g(pg3 pg3Var) {
        boolean z;
        pg3Var.f = 0;
        byte[] bArr = this.a;
        pg3Var.e(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw we8.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw we8.a(sb.toString(), null);
    }

    public final boolean h(pg3 pg3Var) {
        pg3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        pg3Var.e(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            pg3Var.j(bArr.length, false);
            return true;
        }
        pg3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        pg3Var.e(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        pg3Var.j(bArr3.length, false);
        return true;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
