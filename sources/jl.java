// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jl implements lf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final ev3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public nf4 l;
    public m4e m;
    public m4e n;
    public bga o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ufe.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public jl(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        ev3 ev3Var = new ev3();
        this.c = ev3Var;
        this.n = ev3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        long j;
        int g;
        bga bgaVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = ufe.a;
        if (((og3) mf4Var).d == 0 && !h((og3) mf4Var)) {
            throw wd8.a("Could not find AMR header.", null);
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
            m4e m4eVar = this.m;
            ax4 ax4Var = new ax4();
            ax4Var.r = ht7.n(str);
            ax4Var.s = ht7.n(str2);
            ax4Var.t = i3;
            ax4Var.M = 1;
            ax4Var.O = i4;
            uwb.t(ax4Var, m4eVar);
        }
        if (this.g == 0) {
            try {
                g = g((og3) mf4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((og3) mf4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                bgaVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (bgaVar instanceof p16) {
                p16 p16Var = (p16) bgaVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((og3) mf4Var).d + g;
                re reVar = p16Var.b;
                int i6 = reVar.b;
                if (i6 == 0 || j2 - reVar.n0(i6 - 1) >= 100000) {
                    p16Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(mf4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((og3) mf4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new p16(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new if0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            yx2 yx2Var = new yx2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = yx2Var;
                            this.m.d(yx2Var.f);
                        }
                        bga bgaVar2 = this.o;
                        if (bgaVar2 != null) {
                            this.l.E0(bgaVar2);
                        }
                    }
                    if (i == -1) {
                        bga bgaVar3 = this.o;
                        if (bgaVar3 instanceof p16) {
                            long j5 = this.k + this.e;
                            ((p16) bgaVar3).c = j5;
                            this.l.E0(bgaVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((og3) mf4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(mf4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((og3) mf4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        return h((og3) mf4Var);
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        bga bgaVar = this.o;
        if (!(bgaVar instanceof p16)) {
            if (j == 0 || !(bgaVar instanceof yx2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((yx2) bgaVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        p16 p16Var = (p16) bgaVar;
        re reVar = p16Var.b;
        long n0 = reVar.b == 0 ? -9223372036854775807L : reVar.n0(ufe.c(p16Var.a, j));
        this.k = n0;
        if (Math.abs(this.q - n0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.l = nf4Var;
        m4e D0 = nf4Var.D0(0, 1);
        this.m = D0;
        this.n = D0;
        nf4Var.S();
    }

    public final int g(og3 og3Var) {
        boolean z;
        og3Var.f = 0;
        byte[] bArr = this.a;
        og3Var.e(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw wd8.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw wd8.a(sb.toString(), null);
    }

    public final boolean h(og3 og3Var) {
        og3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        og3Var.e(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            og3Var.j(bArr.length, false);
            return true;
        }
        og3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        og3Var.e(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        og3Var.j(bArr3.length, false);
        return true;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
