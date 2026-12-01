// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pj implements l94 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final wp3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public n94 l;
    public a7c m;
    public a7c n;
    public t3a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = jhc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public pj(int i) {
        this.b = i;
        wp3 wp3Var = new wp3();
        this.c = wp3Var;
        this.n = wp3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        long j;
        int g;
        t3a t3aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = jhc.a;
        if (((ic3) m94Var).d == 0 && !h((ic3) m94Var)) {
            throw p28.a("Could not find AMR header.", null);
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
            a7c a7cVar = this.m;
            jq4 jq4Var = new jq4();
            jq4Var.r = pj7.n(str);
            jq4Var.s = pj7.n(str2);
            jq4Var.t = i3;
            jq4Var.M = 1;
            jq4Var.O = i4;
            nsb.w(jq4Var, a7cVar);
        }
        if (this.g == 0) {
            try {
                g = g((ic3) m94Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((ic3) m94Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                t3aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (t3aVar instanceof ls5) {
                ls5 ls5Var = (ls5) t3aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((ic3) m94Var).d + g;
                dd ddVar = ls5Var.b;
                int i6 = ddVar.b;
                if (i6 == 0 || j2 - ddVar.h0(i6 - 1) >= 100000) {
                    ls5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(m94Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((ic3) m94Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new ls5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new ad0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            mu2 mu2Var = new mu2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = mu2Var;
                            this.m.d(mu2Var.f);
                        }
                        t3a t3aVar2 = this.o;
                        if (t3aVar2 != null) {
                            this.l.f0(t3aVar2);
                        }
                    }
                    if (i == -1) {
                        t3a t3aVar3 = this.o;
                        if (t3aVar3 instanceof ls5) {
                            long j5 = this.k + this.e;
                            ((ls5) t3aVar3).c = j5;
                            this.l.f0(t3aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((ic3) m94Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(m94Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((ic3) m94Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        return h((ic3) m94Var);
    }

    @Override // l94
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        t3a t3aVar = this.o;
        if (!(t3aVar instanceof ls5)) {
            if (j == 0 || !(t3aVar instanceof mu2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((mu2) t3aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        ls5 ls5Var = (ls5) t3aVar;
        dd ddVar = ls5Var.b;
        long h0 = ddVar.b == 0 ? -9223372036854775807L : ddVar.h0(jhc.c(ls5Var.a, j));
        this.k = h0;
        if (Math.abs(this.q - h0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.l = n94Var;
        a7c c0 = n94Var.c0(0, 1);
        this.m = c0;
        this.n = c0;
        n94Var.B();
    }

    public final int g(ic3 ic3Var) {
        boolean z;
        ic3Var.f = 0;
        byte[] bArr = this.a;
        ic3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw p28.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw p28.a(sb.toString(), null);
    }

    public final boolean h(ic3 ic3Var) {
        ic3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ic3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ic3Var.l(bArr.length, false);
            return true;
        }
        ic3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ic3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ic3Var.l(bArr3.length, false);
        return true;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
