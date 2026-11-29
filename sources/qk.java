// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qk implements h94 {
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
    public j94 l;
    public y4c m;
    public y4c n;
    public s1a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = ifc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public qk(int i) {
        this.b = i;
        wp3 wp3Var = new wp3();
        this.c = wp3Var;
        this.n = wp3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        long j;
        int g;
        s1a s1aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = ifc.a;
        if (((kc3) i94Var).d == 0 && !h((kc3) i94Var)) {
            throw q08.a("Could not find AMR header.", null);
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
            y4c y4cVar = this.m;
            mp4 mp4Var = new mp4();
            mp4Var.r = hi7.n(str);
            mp4Var.s = hi7.n(str2);
            mp4Var.t = i3;
            mp4Var.M = 1;
            mp4Var.O = i4;
            yqb.v(mp4Var, y4cVar);
        }
        if (this.g == 0) {
            try {
                g = g((kc3) i94Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((kc3) i94Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                s1aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (s1aVar instanceof gr5) {
                gr5 gr5Var = (gr5) s1aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((kc3) i94Var).d + g;
                ee eeVar = gr5Var.b;
                int i6 = eeVar.b;
                if (i6 == 0 || j2 - eeVar.h0(i6 - 1) >= 100000) {
                    gr5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(i94Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((kc3) i94Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new gr5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new qd0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            ou2 ou2Var = new ou2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = ou2Var;
                            this.m.d(ou2Var.f);
                        }
                        s1a s1aVar2 = this.o;
                        if (s1aVar2 != null) {
                            this.l.m0(s1aVar2);
                        }
                    }
                    if (i == -1) {
                        s1a s1aVar3 = this.o;
                        if (s1aVar3 instanceof gr5) {
                            long j5 = this.k + this.e;
                            ((gr5) s1aVar3).c = j5;
                            this.l.m0(s1aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((kc3) i94Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(i94Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((kc3) i94Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        return h((kc3) i94Var);
    }

    @Override // h94
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        s1a s1aVar = this.o;
        if (!(s1aVar instanceof gr5)) {
            if (j == 0 || !(s1aVar instanceof ou2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((ou2) s1aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        gr5 gr5Var = (gr5) s1aVar;
        ee eeVar = gr5Var.b;
        long h0 = eeVar.b == 0 ? -9223372036854775807L : eeVar.h0(ifc.c(gr5Var.a, j));
        this.k = h0;
        if (Math.abs(this.q - h0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.l = j94Var;
        y4c e0 = j94Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        j94Var.B();
    }

    public final int g(kc3 kc3Var) {
        boolean z;
        kc3Var.f = 0;
        byte[] bArr = this.a;
        kc3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw q08.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw q08.a(sb.toString(), null);
    }

    public final boolean h(kc3 kc3Var) {
        kc3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        kc3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            kc3Var.m(bArr.length, false);
            return true;
        }
        kc3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        kc3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        kc3Var.m(bArr3.length, false);
        return true;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
