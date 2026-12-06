// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ek implements ia4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final wq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public ka4 l;
    public p9c m;
    public p9c n;
    public c6a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = dkc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public ek(int i) {
        this.b = i;
        wq3 wq3Var = new wq3();
        this.c = wq3Var;
        this.n = wq3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        long j;
        int g;
        c6a c6aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = dkc.a;
        if (((hd3) ja4Var).d == 0 && !h((hd3) ja4Var)) {
            throw u48.a("Could not find AMR header.", null);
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
            p9c p9cVar = this.m;
            nr4 nr4Var = new nr4();
            nr4Var.r = al7.n(str);
            nr4Var.s = al7.n(str2);
            nr4Var.t = i3;
            nr4Var.M = 1;
            nr4Var.O = i4;
            pvb.v(nr4Var, p9cVar);
        }
        if (this.g == 0) {
            try {
                g = g((hd3) ja4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((hd3) ja4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                c6aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (c6aVar instanceof ut5) {
                ut5 ut5Var = (ut5) c6aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((hd3) ja4Var).d + g;
                rd rdVar = ut5Var.b;
                int i6 = rdVar.b;
                if (i6 == 0 || j2 - rdVar.i0(i6 - 1) >= 100000) {
                    ut5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(ja4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((hd3) ja4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new ut5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new td0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            jv2 jv2Var = new jv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = jv2Var;
                            this.m.d(jv2Var.f);
                        }
                        c6a c6aVar2 = this.o;
                        if (c6aVar2 != null) {
                            this.l.l0(c6aVar2);
                        }
                    }
                    if (i == -1) {
                        c6a c6aVar3 = this.o;
                        if (c6aVar3 instanceof ut5) {
                            long j5 = this.k + this.e;
                            ((ut5) c6aVar3).c = j5;
                            this.l.l0(c6aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((hd3) ja4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(ja4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((hd3) ja4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        return h((hd3) ja4Var);
    }

    @Override // ia4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        c6a c6aVar = this.o;
        if (!(c6aVar instanceof ut5)) {
            if (j == 0 || !(c6aVar instanceof jv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((jv2) c6aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        ut5 ut5Var = (ut5) c6aVar;
        rd rdVar = ut5Var.b;
        long i0 = rdVar.b == 0 ? -9223372036854775807L : rdVar.i0(dkc.c(ut5Var.a, j));
        this.k = i0;
        if (Math.abs(this.q - i0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.l = ka4Var;
        p9c a0 = ka4Var.a0(0, 1);
        this.m = a0;
        this.n = a0;
        ka4Var.B();
    }

    public final int g(hd3 hd3Var) {
        boolean z;
        hd3Var.f = 0;
        byte[] bArr = this.a;
        hd3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw u48.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw u48.a(sb.toString(), null);
    }

    public final boolean h(hd3 hd3Var) {
        hd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        hd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            hd3Var.l(bArr.length, false);
            return true;
        }
        hd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        hd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        hd3Var.l(bArr3.length, false);
        return true;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
