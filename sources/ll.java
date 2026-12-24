// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ll implements tf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final lv3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public vf4 l;
    public vmc m;
    public vmc n;
    public iha o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ayc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public ll(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        lv3 lv3Var = new lv3();
        this.c = lv3Var;
        this.n = lv3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        long j;
        int g;
        iha ihaVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = ayc.a;
        if (((xg3) uf4Var).d == 0 && !h((xg3) uf4Var)) {
            throw bf8.a("Could not find AMR header.", null);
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
            vmc vmcVar = this.m;
            hx4 hx4Var = new hx4();
            hx4Var.r = zt7.n(str);
            hx4Var.s = zt7.n(str2);
            hx4Var.t = i3;
            hx4Var.M = 1;
            hx4Var.O = i4;
            xyb.t(hx4Var, vmcVar);
        }
        if (this.g == 0) {
            try {
                g = g((xg3) uf4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((xg3) uf4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                ihaVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (ihaVar instanceof z16) {
                z16 z16Var = (z16) ihaVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((xg3) uf4Var).d + g;
                re reVar = z16Var.b;
                int i6 = reVar.b;
                if (i6 == 0 || j2 - reVar.n0(i6 - 1) >= 100000) {
                    z16Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(uf4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((xg3) uf4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new z16(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new kf0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            hy2 hy2Var = new hy2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = hy2Var;
                            this.m.d(hy2Var.f);
                        }
                        iha ihaVar2 = this.o;
                        if (ihaVar2 != null) {
                            this.l.A1(ihaVar2);
                        }
                    }
                    if (i == -1) {
                        iha ihaVar3 = this.o;
                        if (ihaVar3 instanceof z16) {
                            long j5 = this.k + this.e;
                            ((z16) ihaVar3).c = j5;
                            this.l.A1(ihaVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((xg3) uf4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(uf4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((xg3) uf4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        return h((xg3) uf4Var);
    }

    @Override // tf4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        iha ihaVar = this.o;
        if (!(ihaVar instanceof z16)) {
            if (j == 0 || !(ihaVar instanceof hy2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((hy2) ihaVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        z16 z16Var = (z16) ihaVar;
        re reVar = z16Var.b;
        long n0 = reVar.b == 0 ? -9223372036854775807L : reVar.n0(ayc.c(z16Var.a, j));
        this.k = n0;
        if (Math.abs(this.q - n0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.l = vf4Var;
        vmc n1 = vf4Var.n1(0, 1);
        this.m = n1;
        this.n = n1;
        vf4Var.a0();
    }

    public final int g(xg3 xg3Var) {
        boolean z;
        xg3Var.f = 0;
        byte[] bArr = this.a;
        xg3Var.h(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw bf8.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw bf8.a(sb.toString(), null);
    }

    public final boolean h(xg3 xg3Var) {
        xg3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        xg3Var.h(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            xg3Var.i(bArr.length, false);
            return true;
        }
        xg3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        xg3Var.h(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        xg3Var.i(bArr3.length, false);
        return true;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
