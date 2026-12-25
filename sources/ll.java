// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ll implements rf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final jv3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public tf4 l;
    public llc m;
    public llc n;
    public iga o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = swc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public ll(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        jv3 jv3Var = new jv3();
        this.c = jv3Var;
        this.n = jv3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        long j;
        int g;
        iga igaVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = swc.a;
        if (((vg3) sf4Var).d == 0 && !h((vg3) sf4Var)) {
            throw be8.a("Could not find AMR header.", null);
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
            llc llcVar = this.m;
            fx4 fx4Var = new fx4();
            fx4Var.r = lt7.n(str);
            fx4Var.s = lt7.n(str2);
            fx4Var.t = i3;
            fx4Var.M = 1;
            fx4Var.O = i4;
            bxb.t(fx4Var, llcVar);
        }
        if (this.g == 0) {
            try {
                g = g((vg3) sf4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((vg3) sf4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                igaVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (igaVar instanceof v16) {
                v16 v16Var = (v16) igaVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((vg3) sf4Var).d + g;
                re reVar = v16Var.b;
                int i6 = reVar.b;
                if (i6 == 0 || j2 - reVar.n0(i6 - 1) >= 100000) {
                    v16Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(sf4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((vg3) sf4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new v16(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new kf0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            fy2 fy2Var = new fy2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = fy2Var;
                            this.m.d(fy2Var.f);
                        }
                        iga igaVar2 = this.o;
                        if (igaVar2 != null) {
                            this.l.z1(igaVar2);
                        }
                    }
                    if (i == -1) {
                        iga igaVar3 = this.o;
                        if (igaVar3 instanceof v16) {
                            long j5 = this.k + this.e;
                            ((v16) igaVar3).c = j5;
                            this.l.z1(igaVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((vg3) sf4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(sf4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((vg3) sf4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        return h((vg3) sf4Var);
    }

    @Override // rf4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        iga igaVar = this.o;
        if (!(igaVar instanceof v16)) {
            if (j == 0 || !(igaVar instanceof fy2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((fy2) igaVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        v16 v16Var = (v16) igaVar;
        re reVar = v16Var.b;
        long n0 = reVar.b == 0 ? -9223372036854775807L : reVar.n0(swc.c(v16Var.a, j));
        this.k = n0;
        if (Math.abs(this.q - n0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.l = tf4Var;
        llc m1 = tf4Var.m1(0, 1);
        this.m = m1;
        this.n = m1;
        tf4Var.Z();
    }

    public final int g(vg3 vg3Var) {
        boolean z;
        vg3Var.f = 0;
        byte[] bArr = this.a;
        vg3Var.h(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw be8.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw be8.a(sb.toString(), null);
    }

    public final boolean h(vg3 vg3Var) {
        vg3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        vg3Var.h(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            vg3Var.i(bArr.length, false);
            return true;
        }
        vg3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        vg3Var.h(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        vg3Var.i(bArr3.length, false);
        return true;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
