// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pj implements n84 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final zo3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public p84 l;
    public o4c m;
    public o4c n;
    public k1a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = xec.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public pj(int i) {
        this.b = i;
        zo3 zo3Var = new zo3();
        this.c = zo3Var;
        this.n = zo3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        long j;
        int g;
        k1a k1aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = xec.a;
        if (((lb3) o84Var).d == 0 && !h((lb3) o84Var)) {
            throw e08.a("Could not find AMR header.", null);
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
            o4c o4cVar = this.m;
            hp4 hp4Var = new hp4();
            hp4Var.r = lh7.n(str);
            hp4Var.s = lh7.n(str2);
            hp4Var.t = i3;
            hp4Var.M = 1;
            hp4Var.O = i4;
            mqb.v(hp4Var, o4cVar);
        }
        if (this.g == 0) {
            try {
                g = g((lb3) o84Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((lb3) o84Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                k1aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (k1aVar instanceof kq5) {
                kq5 kq5Var = (kq5) k1aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((lb3) o84Var).d + g;
                dd ddVar = kq5Var.b;
                int i6 = ddVar.b;
                if (i6 == 0 || j2 - ddVar.h0(i6 - 1) >= 100000) {
                    kq5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(o84Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((lb3) o84Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new kq5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new qc0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            st2 st2Var = new st2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = st2Var;
                            this.m.d(st2Var.f);
                        }
                        k1a k1aVar2 = this.o;
                        if (k1aVar2 != null) {
                            this.l.m0(k1aVar2);
                        }
                    }
                    if (i == -1) {
                        k1a k1aVar3 = this.o;
                        if (k1aVar3 instanceof kq5) {
                            long j5 = this.k + this.e;
                            ((kq5) k1aVar3).c = j5;
                            this.l.m0(k1aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((lb3) o84Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(o84Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((lb3) o84Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        return h((lb3) o84Var);
    }

    @Override // n84
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        k1a k1aVar = this.o;
        if (!(k1aVar instanceof kq5)) {
            if (j == 0 || !(k1aVar instanceof st2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((st2) k1aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        kq5 kq5Var = (kq5) k1aVar;
        dd ddVar = kq5Var.b;
        long h0 = ddVar.b == 0 ? -9223372036854775807L : ddVar.h0(xec.c(kq5Var.a, j));
        this.k = h0;
        if (Math.abs(this.q - h0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.l = p84Var;
        o4c e0 = p84Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        p84Var.D();
    }

    public final int g(lb3 lb3Var) {
        boolean z;
        lb3Var.f = 0;
        byte[] bArr = this.a;
        lb3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw e08.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw e08.a(sb.toString(), null);
    }

    public final boolean h(lb3 lb3Var) {
        lb3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        lb3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            lb3Var.m(bArr.length, false);
            return true;
        }
        lb3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        lb3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        lb3Var.m(bArr3.length, false);
        return true;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
