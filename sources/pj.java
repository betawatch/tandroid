// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pj implements k94 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final vp3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public m94 l;
    public c7c m;
    public c7c n;
    public u3a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = mhc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public pj(int i) {
        this.b = i;
        vp3 vp3Var = new vp3();
        this.c = vp3Var;
        this.n = vp3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        long j;
        int g;
        u3a u3aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = mhc.a;
        if (((ic3) l94Var).d == 0 && !h((ic3) l94Var)) {
            throw q28.a("Could not find AMR header.", null);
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
            c7c c7cVar = this.m;
            iq4 iq4Var = new iq4();
            iq4Var.r = pj7.n(str);
            iq4Var.s = pj7.n(str2);
            iq4Var.t = i3;
            iq4Var.M = 1;
            iq4Var.O = i4;
            psb.w(iq4Var, c7cVar);
        }
        if (this.g == 0) {
            try {
                g = g((ic3) l94Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((ic3) l94Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                u3aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (u3aVar instanceof ks5) {
                ks5 ks5Var = (ks5) u3aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((ic3) l94Var).d + g;
                dd ddVar = ks5Var.b;
                int i6 = ddVar.b;
                if (i6 == 0 || j2 - ddVar.h0(i6 - 1) >= 100000) {
                    ks5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(l94Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((ic3) l94Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new ks5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new ad0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            mu2 mu2Var = new mu2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = mu2Var;
                            this.m.d(mu2Var.f);
                        }
                        u3a u3aVar2 = this.o;
                        if (u3aVar2 != null) {
                            this.l.f0(u3aVar2);
                        }
                    }
                    if (i == -1) {
                        u3a u3aVar3 = this.o;
                        if (u3aVar3 instanceof ks5) {
                            long j5 = this.k + this.e;
                            ((ks5) u3aVar3).c = j5;
                            this.l.f0(u3aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((ic3) l94Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(l94Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((ic3) l94Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        return h((ic3) l94Var);
    }

    @Override // k94
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        u3a u3aVar = this.o;
        if (!(u3aVar instanceof ks5)) {
            if (j == 0 || !(u3aVar instanceof mu2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((mu2) u3aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        ks5 ks5Var = (ks5) u3aVar;
        dd ddVar = ks5Var.b;
        long h0 = ddVar.b == 0 ? -9223372036854775807L : ddVar.h0(mhc.c(ks5Var.a, j));
        this.k = h0;
        if (Math.abs(this.q - h0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.l = m94Var;
        c7c c0 = m94Var.c0(0, 1);
        this.m = c0;
        this.n = c0;
        m94Var.B();
    }

    public final int g(ic3 ic3Var) {
        boolean z;
        ic3Var.f = 0;
        byte[] bArr = this.a;
        ic3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw q28.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw q28.a(sb.toString(), null);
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

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
