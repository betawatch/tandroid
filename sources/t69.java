// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t69 implements za4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public yn4 i;
    public bb4 j;
    public boolean k;
    public final u2c a = new u2c(0);
    public final p68 c = new p68(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final r69 d = new r69((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // za4
    public final int b(ab4 ab4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        zx3 zx3Var;
        r69 r69Var = this.d;
        u2c u2cVar = r69Var.b;
        this.j.getClass();
        long j3 = ((yd3) ab4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !r69Var.d) {
            p68 p68Var = r69Var.c;
            if (!r69Var.f) {
                yd3 yd3Var = (yd3) ab4Var;
                long j5 = yd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (yd3Var.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                p68Var.K(min);
                yd3Var.f = 0;
                yd3Var.f(p68Var.a, 0, min, false);
                int i = p68Var.b;
                int i2 = p68Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (r69.b(i2, p68Var.a) == 442) {
                        p68Var.N(i2 + 4);
                        long c = r69.c(p68Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                r69Var.h = j4;
                r69Var.f = true;
                return 0;
            }
            if (r69Var.h == -9223372036854775807L) {
                r69Var.a((yd3) ab4Var);
                return 0;
            }
            if (r69Var.e) {
                long j7 = r69Var.g;
                if (j7 == -9223372036854775807L) {
                    r69Var.a((yd3) ab4Var);
                    return 0;
                }
                r69Var.i = u2cVar.c(r69Var.h) - u2cVar.b(j7);
                r69Var.a((yd3) ab4Var);
                return 0;
            }
            yd3 yd3Var2 = (yd3) ab4Var;
            int min2 = (int) Math.min(20000L, yd3Var2.c);
            if (yd3Var2.d != 0) {
                e31Var.a = 0L;
                return 1;
            }
            p68Var.K(min2);
            yd3Var2.f = 0;
            yd3Var2.f(p68Var.a, 0, min2, false);
            int i3 = p68Var.b;
            int i4 = p68Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (r69.b(i3, p68Var.a) == 442) {
                    p68Var.N(i3 + 4);
                    long c2 = r69.c(p68Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            r69Var.g = j4;
            r69Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = r69Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                yn4 yn4Var = new yn4(new kle(), new vt4(u2cVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = yn4Var;
                this.j.w0(yn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.w0(new zd0(j8));
            }
        }
        yn4 yn4Var2 = this.i;
        if (yn4Var2 != null && yn4Var2.c != null) {
            return yn4Var2.a((yd3) ab4Var, e31Var);
        }
        yd3 yd3Var3 = (yd3) ab4Var;
        yd3Var3.f = r2;
        long g = j3 != -1 ? j3 - yd3Var3.g() : -1L;
        if (g != -1 && g < 4) {
            g();
            return -1;
        }
        p68 p68Var2 = this.c;
        if (!yd3Var3.f(p68Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        p68Var2.N(r2);
        int m = p68Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            yd3Var3.f(p68Var2.a, r2, 10, r2);
            p68Var2.N(9);
            yd3Var3.l((p68Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            yd3Var3.f(p68Var2.a, r2, 2, r2);
            p68Var2.N(r2);
            yd3Var3.l(p68Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            yd3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & ov7.d4;
        SparseArray sparseArray = this.b;
        s69 s69Var = (s69) sparseArray.get(i5);
        if (!this.e) {
            if (s69Var == null) {
                if (i5 == 189) {
                    zx3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = yd3Var3.d;
                } else if ((m & ov7.A3) == 192) {
                    zx3Var = new lo7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = yd3Var3.d;
                } else if ((m & ov7.O3) == 224) {
                    zx3Var = new gk5(null, "video/mp2p");
                    this.g = r3;
                    this.h = yd3Var3.d;
                } else {
                    zx3Var = null;
                }
                if (zx3Var != null) {
                    zx3Var.h(this.j, new mgc(i5, 256));
                    s69Var = new s69(zx3Var, this.a);
                    sparseArray.put(i5, s69Var);
                }
            }
            if (yd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.C();
            }
        }
        yd3Var3.f(p68Var2.a, r2, 2, r2);
        p68Var2.N(r2);
        int H = p68Var2.H() + 6;
        if (s69Var == null) {
            yd3Var3.l(H, r2);
            return r2;
        }
        p68Var2.K(H);
        yd3Var3.d(p68Var2.a, r2, H, r2);
        p68Var2.N(6);
        zx3 zx3Var2 = s69Var.a;
        nf1 nf1Var = s69Var.c;
        p68Var2.k(r2, 3, nf1Var.b);
        nf1Var.l(r2);
        nf1Var.n(8);
        s69Var.d = nf1Var.e();
        s69Var.e = nf1Var.e();
        nf1Var.n(6);
        p68Var2.k(r2, nf1Var.f(8), nf1Var.b);
        nf1Var.l(r2);
        u2c u2cVar2 = s69Var.b;
        if (s69Var.d) {
            nf1Var.n(4);
            nf1Var.n(r3);
            nf1Var.n(r3);
            long f = (nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
            nf1Var.n(r3);
            if (!s69Var.f && s69Var.e) {
                nf1Var.n(4);
                nf1Var.n(r3);
                nf1Var.n(r3);
                nf1Var.n(r3);
                u2cVar2.b((nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
                s69Var.f = r3;
            }
            j2 = u2cVar2.b(f);
        } else {
            j2 = j;
        }
        zx3Var2.g(4, j2);
        zx3Var2.b(p68Var2);
        zx3Var2.e();
        p68Var2.M(p68Var2.a.length);
        return r2;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        byte[] bArr = new byte[14];
        yd3 yd3Var = (yd3) ab4Var;
        yd3Var.f(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            yd3Var.a(bArr[13] & 7, false);
            yd3Var.f(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        u2c u2cVar = this.a;
        boolean z = u2cVar.e() == -9223372036854775807L;
        if (!z) {
            long d = u2cVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            u2cVar.g(j2);
        }
        yn4 yn4Var = this.i;
        if (yn4Var != null) {
            yn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            s69 s69Var = (s69) sparseArray.valueAt(i);
            s69Var.f = false;
            s69Var.a.d();
            i++;
        }
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.j = bb4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((s69) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
