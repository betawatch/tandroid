// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jk implements la4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final yq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public na4 l;
    public dac m;
    public dac n;
    public q6a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = nkc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public jk(int i) {
        this.b = i;
        yq3 yq3Var = new yq3();
        this.c = yq3Var;
        this.n = yq3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        long j;
        int g;
        q6a q6aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = nkc.a;
        if (((kd3) ma4Var).d == 0 && !h((kd3) ma4Var)) {
            throw r58.a("Could not find AMR header.", null);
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
            dac dacVar = this.m;
            rr4 rr4Var = new rr4();
            rr4Var.r = tl7.n(str);
            rr4Var.s = tl7.n(str2);
            rr4Var.t = i3;
            rr4Var.M = 1;
            rr4Var.O = i4;
            gwb.v(rr4Var, dacVar);
        }
        if (this.g == 0) {
            try {
                g = g((kd3) ma4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((kd3) ma4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                q6aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (q6aVar instanceof xu5) {
                xu5 xu5Var = (xu5) q6aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((kd3) ma4Var).d + g;
                pd pdVar = xu5Var.b;
                int i6 = pdVar.b;
                if (i6 == 0 || j2 - pdVar.i0(i6 - 1) >= 100000) {
                    xu5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(ma4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((kd3) ma4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new xu5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new yd0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            nv2 nv2Var = new nv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = nv2Var;
                            this.m.d(nv2Var.f);
                        }
                        q6a q6aVar2 = this.o;
                        if (q6aVar2 != null) {
                            this.l.Q0(q6aVar2);
                        }
                    }
                    if (i == -1) {
                        q6a q6aVar3 = this.o;
                        if (q6aVar3 instanceof xu5) {
                            long j5 = this.k + this.e;
                            ((xu5) q6aVar3).c = j5;
                            this.l.Q0(q6aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((kd3) ma4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(ma4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((kd3) ma4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        return h((kd3) ma4Var);
    }

    @Override // la4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        q6a q6aVar = this.o;
        if (!(q6aVar instanceof xu5)) {
            if (j == 0 || !(q6aVar instanceof nv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((nv2) q6aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        xu5 xu5Var = (xu5) q6aVar;
        pd pdVar = xu5Var.b;
        long i0 = pdVar.b == 0 ? -9223372036854775807L : pdVar.i0(nkc.c(xu5Var.a, j));
        this.k = i0;
        if (Math.abs(this.q - i0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.l = na4Var;
        dac o0 = na4Var.o0(0, 1);
        this.m = o0;
        this.n = o0;
        na4Var.B();
    }

    public final int g(kd3 kd3Var) {
        boolean z;
        kd3Var.f = 0;
        byte[] bArr = this.a;
        kd3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw r58.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw r58.a(sb.toString(), null);
    }

    public final boolean h(kd3 kd3Var) {
        kd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        kd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            kd3Var.l(bArr.length, false);
            return true;
        }
        kd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        kd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        kd3Var.l(bArr3.length, false);
        return true;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
