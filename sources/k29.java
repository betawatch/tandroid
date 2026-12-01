// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k29 implements l94 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public cm4 i;
    public n94 j;
    public boolean k;
    public final xxb a = new xxb(0);
    public final m28 c = new m28(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final i29 d = new i29((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        kw3 kw3Var;
        i29 i29Var = this.d;
        xxb xxbVar = i29Var.b;
        this.j.getClass();
        long j3 = ((ic3) m94Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !i29Var.d) {
            m28 m28Var = i29Var.c;
            if (!i29Var.f) {
                ic3 ic3Var = (ic3) m94Var;
                long j5 = ic3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (ic3Var.d != j6) {
                    h21Var.a = j6;
                    return 1;
                }
                m28Var.K(min);
                ic3Var.f = 0;
                ic3Var.d(m28Var.a, 0, min, false);
                int i = m28Var.b;
                int i2 = m28Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (i29.b(i2, m28Var.a) == 442) {
                        m28Var.N(i2 + 4);
                        long c = i29.c(m28Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                i29Var.h = j4;
                i29Var.f = true;
                return 0;
            }
            if (i29Var.h == -9223372036854775807L) {
                i29Var.a((ic3) m94Var);
                return 0;
            }
            if (i29Var.e) {
                long j7 = i29Var.g;
                if (j7 == -9223372036854775807L) {
                    i29Var.a((ic3) m94Var);
                    return 0;
                }
                i29Var.i = xxbVar.c(i29Var.h) - xxbVar.b(j7);
                i29Var.a((ic3) m94Var);
                return 0;
            }
            ic3 ic3Var2 = (ic3) m94Var;
            int min2 = (int) Math.min(20000L, ic3Var2.c);
            if (ic3Var2.d != 0) {
                h21Var.a = 0L;
                return 1;
            }
            m28Var.K(min2);
            ic3Var2.f = 0;
            ic3Var2.d(m28Var.a, 0, min2, false);
            int i3 = m28Var.b;
            int i4 = m28Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (i29.b(i3, m28Var.a) == 442) {
                    m28Var.N(i3 + 4);
                    long c2 = i29.c(m28Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            i29Var.g = j4;
            i29Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = i29Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                cm4 cm4Var = new cm4(new mge(), new jl4(xxbVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = cm4Var;
                this.j.f0(cm4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.f0(new ad0(j8));
            }
        }
        cm4 cm4Var2 = this.i;
        if (cm4Var2 != null && cm4Var2.c != null) {
            return cm4Var2.a((ic3) m94Var, h21Var);
        }
        ic3 ic3Var3 = (ic3) m94Var;
        ic3Var3.f = r2;
        long e = j3 != -1 ? j3 - ic3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        m28 m28Var2 = this.c;
        if (!ic3Var3.d(m28Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        m28Var2.N(r2);
        int m = m28Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            ic3Var3.d(m28Var2.a, r2, 10, r2);
            m28Var2.N(9);
            ic3Var3.l((m28Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            ic3Var3.d(m28Var2.a, r2, 2, r2);
            m28Var2.N(r2);
            ic3Var3.l(m28Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            ic3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & nr7.d4;
        SparseArray sparseArray = this.b;
        j29 j29Var = (j29) sparseArray.get(i5);
        if (!this.e) {
            if (j29Var == null) {
                if (i5 == 189) {
                    kw3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = ic3Var3.d;
                } else if ((m & nr7.A3) == 192) {
                    kw3Var = new ol7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = ic3Var3.d;
                } else if ((m & nr7.O3) == 224) {
                    kw3Var = new zg5(null, "video/mp2p");
                    this.g = r3;
                    this.h = ic3Var3.d;
                } else {
                    kw3Var = null;
                }
                if (kw3Var != null) {
                    kw3Var.h(this.j, new nbc(i5, 256));
                    j29Var = new j29(kw3Var, this.a);
                    sparseArray.put(i5, j29Var);
                }
            }
            if (ic3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.B();
            }
        }
        ic3Var3.d(m28Var2.a, r2, 2, r2);
        m28Var2.N(r2);
        int H = m28Var2.H() + 6;
        if (j29Var == null) {
            ic3Var3.l(H, r2);
            return r2;
        }
        m28Var2.K(H);
        ic3Var3.c(m28Var2.a, r2, H, r2);
        m28Var2.N(6);
        kw3 kw3Var2 = j29Var.a;
        ne1 ne1Var = j29Var.c;
        m28Var2.k(r2, 3, ne1Var.b);
        ne1Var.l(r2);
        ne1Var.n(8);
        j29Var.d = ne1Var.e();
        j29Var.e = ne1Var.e();
        ne1Var.n(6);
        m28Var2.k(r2, ne1Var.f(8), ne1Var.b);
        ne1Var.l(r2);
        xxb xxbVar2 = j29Var.b;
        if (j29Var.d) {
            ne1Var.n(4);
            ne1Var.n(r3);
            ne1Var.n(r3);
            long f = (ne1Var.f(3) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15);
            ne1Var.n(r3);
            if (!j29Var.f && j29Var.e) {
                ne1Var.n(4);
                ne1Var.n(r3);
                ne1Var.n(r3);
                ne1Var.n(r3);
                xxbVar2.b((ne1Var.f(3) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15));
                j29Var.f = r3;
            }
            j2 = xxbVar2.b(f);
        } else {
            j2 = j;
        }
        kw3Var2.g(4, j2);
        kw3Var2.b(m28Var2);
        kw3Var2.e();
        m28Var2.M(m28Var2.a.length);
        return r2;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        byte[] bArr = new byte[14];
        ic3 ic3Var = (ic3) m94Var;
        ic3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ic3Var.a(bArr[13] & 7, false);
            ic3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // l94
    public final void d(long j, long j2) {
        xxb xxbVar = this.a;
        boolean z = xxbVar.e() == -9223372036854775807L;
        if (!z) {
            long d = xxbVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            xxbVar.g(j2);
        }
        cm4 cm4Var = this.i;
        if (cm4Var != null) {
            cm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            j29 j29Var = (j29) sparseArray.valueAt(i);
            j29Var.f = false;
            j29Var.a.d();
            i++;
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.j = n94Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((j29) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
