// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kk implements za4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final sr3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public bb4 l;
    public wec m;
    public wec n;
    public v9a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = spc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        sr3 sr3Var = new sr3();
        this.c = sr3Var;
        this.n = sr3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
        long j;
        int g;
        v9a v9aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = spc.a;
        if (((sd3) ab4Var).d == 0 && !h((sd3) ab4Var)) {
            throw p88.a("Could not find AMR header.", null);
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
            wec wecVar = this.m;
            hs4 hs4Var = new hs4();
            hs4Var.r = yn7.n(str);
            hs4Var.s = yn7.n(str2);
            hs4Var.t = i3;
            hs4Var.M = 1;
            hs4Var.O = i4;
            m0c.v(hs4Var, wecVar);
        }
        if (this.g == 0) {
            try {
                g = g((sd3) ab4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((sd3) ab4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                v9aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (v9aVar instanceof hw5) {
                hw5 hw5Var = (hw5) v9aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((sd3) ab4Var).d + g;
                qd qdVar = hw5Var.b;
                int i6 = qdVar.b;
                if (i6 == 0 || j2 - qdVar.h0(i6 - 1) >= 100000) {
                    hw5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(ab4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((sd3) ab4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new hw5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new zd0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            xv2 xv2Var = new xv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = xv2Var;
                            this.m.d(xv2Var.f);
                        }
                        v9a v9aVar2 = this.o;
                        if (v9aVar2 != null) {
                            this.l.u0(v9aVar2);
                        }
                    }
                    if (i == -1) {
                        v9a v9aVar3 = this.o;
                        if (v9aVar3 instanceof hw5) {
                            long j5 = this.k + this.e;
                            ((hw5) v9aVar3).c = j5;
                            this.l.u0(v9aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((sd3) ab4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(ab4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((sd3) ab4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        return h((sd3) ab4Var);
    }

    @Override // za4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        v9a v9aVar = this.o;
        if (!(v9aVar instanceof hw5)) {
            if (j == 0 || !(v9aVar instanceof xv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((xv2) v9aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        hw5 hw5Var = (hw5) v9aVar;
        qd qdVar = hw5Var.b;
        long h0 = qdVar.b == 0 ? -9223372036854775807L : qdVar.h0(spc.c(hw5Var.a, j));
        this.k = h0;
        if (Math.abs(this.q - h0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.l = bb4Var;
        wec r0 = bb4Var.r0(0, 1);
        this.m = r0;
        this.n = r0;
        bb4Var.j0();
    }

    public final int g(sd3 sd3Var) {
        boolean z;
        sd3Var.f = 0;
        byte[] bArr = this.a;
        sd3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw p88.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw p88.a(sb.toString(), null);
    }

    public final boolean h(sd3 sd3Var) {
        sd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        sd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            sd3Var.m(bArr.length, false);
            return true;
        }
        sd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        sd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        sd3Var.m(bArr3.length, false);
        return true;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
