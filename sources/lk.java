// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lk implements pe4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final eu3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public re4 l;
    public rkc m;
    public rkc n;
    public sfa o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ovc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public lk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        eu3 eu3Var = new eu3();
        this.c = eu3Var;
        this.n = eu3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        long j;
        int g;
        sfa sfaVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = ovc.a;
        if (((tf3) qe4Var).d == 0 && !h((tf3) qe4Var)) {
            throw md8.a("Could not find AMR header.", null);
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
            rkc rkcVar = this.m;
            dw4 dw4Var = new dw4();
            dw4Var.r = ns7.n(str);
            dw4Var.s = ns7.n(str2);
            dw4Var.t = i3;
            dw4Var.M = 1;
            dw4Var.O = i4;
            cyb.t(dw4Var, rkcVar);
        }
        if (this.g == 0) {
            try {
                g = g((tf3) qe4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((tf3) qe4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                sfaVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (sfaVar instanceof s06) {
                s06 s06Var = (s06) sfaVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((tf3) qe4Var).d + g;
                rd rdVar = s06Var.b;
                int i6 = rdVar.b;
                if (i6 == 0 || j2 - rdVar.n0(i6 - 1) >= 100000) {
                    s06Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(qe4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((tf3) qe4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new s06(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new ke0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            ex2 ex2Var = new ex2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = ex2Var;
                            this.m.d(ex2Var.f);
                        }
                        sfa sfaVar2 = this.o;
                        if (sfaVar2 != null) {
                            this.l.S1(sfaVar2);
                        }
                    }
                    if (i == -1) {
                        sfa sfaVar3 = this.o;
                        if (sfaVar3 instanceof s06) {
                            long j5 = this.k + this.e;
                            ((s06) sfaVar3).c = j5;
                            this.l.S1(sfaVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((tf3) qe4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(qe4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((tf3) qe4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        return h((tf3) qe4Var);
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        sfa sfaVar = this.o;
        if (!(sfaVar instanceof s06)) {
            if (j == 0 || !(sfaVar instanceof ex2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((ex2) sfaVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        s06 s06Var = (s06) sfaVar;
        rd rdVar = s06Var.b;
        long n0 = rdVar.b == 0 ? -9223372036854775807L : rdVar.n0(ovc.c(s06Var.a, j));
        this.k = n0;
        if (Math.abs(this.q - n0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.l = re4Var;
        rkc I1 = re4Var.I1(0, 1);
        this.m = I1;
        this.n = I1;
        re4Var.E0();
    }

    public final int g(tf3 tf3Var) {
        boolean z;
        tf3Var.f = 0;
        byte[] bArr = this.a;
        tf3Var.l(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw md8.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw md8.a(sb.toString(), null);
    }

    public final boolean h(tf3 tf3Var) {
        tf3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        tf3Var.l(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            tf3Var.h(bArr.length, false);
            return true;
        }
        tf3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        tf3Var.l(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        tf3Var.h(bArr3.length, false);
        return true;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
