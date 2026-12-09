// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kk implements ma4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final zq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public oa4 l;
    public jac m;
    public jac n;
    public w6a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = wkc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        zq3 zq3Var = new zq3();
        this.c = zq3Var;
        this.n = zq3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        long j;
        int g;
        w6a w6aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = wkc.a;
        if (((md3) na4Var).d == 0 && !h((md3) na4Var)) {
            throw c68.a("Could not find AMR header.", null);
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
            jac jacVar = this.m;
            tr4 tr4Var = new tr4();
            tr4Var.r = gm7.n(str);
            tr4Var.s = gm7.n(str2);
            tr4Var.t = i3;
            tr4Var.M = 1;
            tr4Var.O = i4;
            kwb.v(tr4Var, jacVar);
        }
        if (this.g == 0) {
            try {
                g = g((md3) na4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((md3) na4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                w6aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (w6aVar instanceof yu5) {
                yu5 yu5Var = (yu5) w6aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((md3) na4Var).d + g;
                qd qdVar = yu5Var.b;
                int i6 = qdVar.b;
                if (i6 == 0 || j2 - qdVar.i0(i6 - 1) >= 100000) {
                    yu5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(na4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((md3) na4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new yu5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new yd0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            pv2 pv2Var = new pv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = pv2Var;
                            this.m.d(pv2Var.f);
                        }
                        w6a w6aVar2 = this.o;
                        if (w6aVar2 != null) {
                            this.l.x0(w6aVar2);
                        }
                    }
                    if (i == -1) {
                        w6a w6aVar3 = this.o;
                        if (w6aVar3 instanceof yu5) {
                            long j5 = this.k + this.e;
                            ((yu5) w6aVar3).c = j5;
                            this.l.x0(w6aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((md3) na4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(na4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((md3) na4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        return h((md3) na4Var);
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        w6a w6aVar = this.o;
        if (!(w6aVar instanceof yu5)) {
            if (j == 0 || !(w6aVar instanceof pv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((pv2) w6aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        yu5 yu5Var = (yu5) w6aVar;
        qd qdVar = yu5Var.b;
        long i0 = qdVar.b == 0 ? -9223372036854775807L : qdVar.i0(wkc.c(yu5Var.a, j));
        this.k = i0;
        if (Math.abs(this.q - i0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.l = oa4Var;
        jac m0 = oa4Var.m0(0, 1);
        this.m = m0;
        this.n = m0;
        oa4Var.A();
    }

    public final int g(md3 md3Var) {
        boolean z;
        md3Var.f = 0;
        byte[] bArr = this.a;
        md3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw c68.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw c68.a(sb.toString(), null);
    }

    public final boolean h(md3 md3Var) {
        md3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        md3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            md3Var.l(bArr.length, false);
            return true;
        }
        md3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        md3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        md3Var.l(bArr3.length, false);
        return true;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
