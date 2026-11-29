// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g09 implements h94 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public hl4 i;
    public j94 j;
    public boolean k;
    public final wvb a = new wvb(0);
    public final n08 c = new n08(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final e09 d = new e09((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        fw3 fw3Var;
        e09 e09Var = this.d;
        wvb wvbVar = e09Var.b;
        this.j.getClass();
        long j3 = ((kc3) i94Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !e09Var.d) {
            n08 n08Var = e09Var.c;
            if (!e09Var.f) {
                kc3 kc3Var = (kc3) i94Var;
                long j5 = kc3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (kc3Var.d != j6) {
                    v21Var.a = j6;
                    return 1;
                }
                n08Var.K(min);
                kc3Var.f = 0;
                kc3Var.d(n08Var.a, 0, min, false);
                int i = n08Var.b;
                int i2 = n08Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (e09.b(i2, n08Var.a) == 442) {
                        n08Var.N(i2 + 4);
                        long c = e09.c(n08Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                e09Var.h = j4;
                e09Var.f = true;
                return 0;
            }
            if (e09Var.h == -9223372036854775807L) {
                e09Var.a((kc3) i94Var);
                return 0;
            }
            if (e09Var.e) {
                long j7 = e09Var.g;
                if (j7 == -9223372036854775807L) {
                    e09Var.a((kc3) i94Var);
                    return 0;
                }
                e09Var.i = wvbVar.c(e09Var.h) - wvbVar.b(j7);
                e09Var.a((kc3) i94Var);
                return 0;
            }
            kc3 kc3Var2 = (kc3) i94Var;
            int min2 = (int) Math.min(20000L, kc3Var2.c);
            if (kc3Var2.d != 0) {
                v21Var.a = 0L;
                return 1;
            }
            n08Var.K(min2);
            kc3Var2.f = 0;
            kc3Var2.d(n08Var.a, 0, min2, false);
            int i3 = n08Var.b;
            int i4 = n08Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (e09.b(i3, n08Var.a) == 442) {
                    n08Var.N(i3 + 4);
                    long c2 = e09.c(n08Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            e09Var.g = j4;
            e09Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = e09Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                hl4 hl4Var = new hl4(new dee(), new pk4(wvbVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = hl4Var;
                this.j.m0(hl4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new qd0(j8));
            }
        }
        hl4 hl4Var2 = this.i;
        if (hl4Var2 != null && hl4Var2.c != null) {
            return hl4Var2.a((kc3) i94Var, v21Var);
        }
        kc3 kc3Var3 = (kc3) i94Var;
        kc3Var3.f = r2;
        long e = j3 != -1 ? j3 - kc3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        n08 n08Var2 = this.c;
        if (!kc3Var3.d(n08Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        n08Var2.N(r2);
        int m = n08Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            kc3Var3.d(n08Var2.a, r2, 10, r2);
            n08Var2.N(9);
            kc3Var3.m((n08Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            kc3Var3.d(n08Var2.a, r2, 2, r2);
            n08Var2.N(r2);
            kc3Var3.m(n08Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            kc3Var3.m(r3, r2);
            return r2;
        }
        int i5 = m & op7.d4;
        SparseArray sparseArray = this.b;
        f09 f09Var = (f09) sparseArray.get(i5);
        if (!this.e) {
            if (f09Var == null) {
                if (i5 == 189) {
                    fw3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = kc3Var3.d;
                } else if ((m & op7.A3) == 192) {
                    fw3Var = new gk7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = kc3Var3.d;
                } else if ((m & op7.O3) == 224) {
                    fw3Var = new sf5(null, "video/mp2p");
                    this.g = r3;
                    this.h = kc3Var3.d;
                } else {
                    fw3Var = null;
                }
                if (fw3Var != null) {
                    fw3Var.h(this.j, new m9c(i5, 256));
                    f09Var = new f09(fw3Var, this.a);
                    sparseArray.put(i5, f09Var);
                }
            }
            if (kc3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.B();
            }
        }
        kc3Var3.d(n08Var2.a, r2, 2, r2);
        n08Var2.N(r2);
        int H = n08Var2.H() + 6;
        if (f09Var == null) {
            kc3Var3.m(H, r2);
            return r2;
        }
        n08Var2.K(H);
        kc3Var3.c(n08Var2.a, r2, H, r2);
        n08Var2.N(6);
        fw3 fw3Var2 = f09Var.a;
        ze1 ze1Var = f09Var.c;
        n08Var2.k(r2, 3, ze1Var.b);
        ze1Var.l(r2);
        ze1Var.n(8);
        f09Var.d = ze1Var.e();
        f09Var.e = ze1Var.e();
        ze1Var.n(6);
        n08Var2.k(r2, ze1Var.f(8), ze1Var.b);
        ze1Var.l(r2);
        wvb wvbVar2 = f09Var.b;
        if (f09Var.d) {
            ze1Var.n(4);
            ze1Var.n(r3);
            ze1Var.n(r3);
            long f = (ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15);
            ze1Var.n(r3);
            if (!f09Var.f && f09Var.e) {
                ze1Var.n(4);
                ze1Var.n(r3);
                ze1Var.n(r3);
                ze1Var.n(r3);
                wvbVar2.b((ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15));
                f09Var.f = r3;
            }
            j2 = wvbVar2.b(f);
        } else {
            j2 = j;
        }
        fw3Var2.g(4, j2);
        fw3Var2.b(n08Var2);
        fw3Var2.e();
        n08Var2.M(n08Var2.a.length);
        return r2;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        byte[] bArr = new byte[14];
        kc3 kc3Var = (kc3) i94Var;
        kc3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            kc3Var.a(bArr[13] & 7, false);
            kc3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // h94
    public final void d(long j, long j2) {
        wvb wvbVar = this.a;
        boolean z = wvbVar.e() == -9223372036854775807L;
        if (!z) {
            long d = wvbVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            wvbVar.g(j2);
        }
        hl4 hl4Var = this.i;
        if (hl4Var != null) {
            hl4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            f09 f09Var = (f09) sparseArray.valueAt(i);
            f09Var.f = false;
            f09Var.a.d();
            i++;
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.j = j94Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((f09) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
