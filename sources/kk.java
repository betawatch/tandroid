// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kk implements cb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final pr3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public eb4 l;
    public fcc m;
    public fcc n;
    public y7a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = pmc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        pr3 pr3Var = new pr3();
        this.c = pr3Var;
        this.n = pr3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        long j;
        int g;
        y7a y7aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = pmc.a;
        if (((yd3) db4Var).d == 0 && !h((yd3) db4Var)) {
            throw w68.a("Could not find AMR header.", null);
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
            fcc fccVar = this.m;
            hs4 hs4Var = new hs4();
            hs4Var.r = um7.n(str);
            hs4Var.s = um7.n(str2);
            hs4Var.t = i3;
            hs4Var.M = 1;
            hs4Var.O = i4;
            l4c.v(hs4Var, fccVar);
        }
        if (this.g == 0) {
            try {
                g = g((yd3) db4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((yd3) db4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                y7aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (y7aVar instanceof vv5) {
                vv5 vv5Var = (vv5) y7aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((yd3) db4Var).d + g;
                qd qdVar = vv5Var.b;
                int i6 = qdVar.b;
                if (i6 == 0 || j2 - qdVar.g0(i6 - 1) >= 100000) {
                    vv5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(db4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((yd3) db4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new vv5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new zd0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            zv2 zv2Var = new zv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = zv2Var;
                            this.m.d(zv2Var.f);
                        }
                        y7a y7aVar2 = this.o;
                        if (y7aVar2 != null) {
                            this.l.w0(y7aVar2);
                        }
                    }
                    if (i == -1) {
                        y7a y7aVar3 = this.o;
                        if (y7aVar3 instanceof vv5) {
                            long j5 = this.k + this.e;
                            ((vv5) y7aVar3).c = j5;
                            this.l.w0(y7aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((yd3) db4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(db4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((yd3) db4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        return h((yd3) db4Var);
    }

    @Override // cb4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        y7a y7aVar = this.o;
        if (!(y7aVar instanceof vv5)) {
            if (j == 0 || !(y7aVar instanceof zv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((zv2) y7aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        vv5 vv5Var = (vv5) y7aVar;
        qd qdVar = vv5Var.b;
        long g0 = qdVar.b == 0 ? -9223372036854775807L : qdVar.g0(pmc.c(vv5Var.a, j));
        this.k = g0;
        if (Math.abs(this.q - g0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.l = eb4Var;
        fcc m0 = eb4Var.m0(0, 1);
        this.m = m0;
        this.n = m0;
        eb4Var.C();
    }

    public final int g(yd3 yd3Var) {
        boolean z;
        yd3Var.f = 0;
        byte[] bArr = this.a;
        yd3Var.f(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw w68.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw w68.a(sb.toString(), null);
    }

    public final boolean h(yd3 yd3Var) {
        yd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        yd3Var.f(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            yd3Var.l(bArr.length, false);
            return true;
        }
        yd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        yd3Var.f(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        yd3Var.l(bArr3.length, false);
        return true;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
