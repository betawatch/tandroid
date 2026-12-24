// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t89 implements za4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public yn4 i;
    public bb4 j;
    public boolean k;
    public final w5c a = new w5c(0);
    public final m88 c = new m88(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final r89 d = new r89((byte) 0);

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
    public final int b(ab4 ab4Var, b31 b31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        dy3 dy3Var;
        r89 r89Var = this.d;
        w5c w5cVar = r89Var.b;
        this.j.getClass();
        long j3 = ((sd3) ab4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !r89Var.d) {
            m88 m88Var = r89Var.c;
            if (!r89Var.f) {
                sd3 sd3Var = (sd3) ab4Var;
                long j5 = sd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (sd3Var.d != j6) {
                    b31Var.a = j6;
                    return 1;
                }
                m88Var.K(min);
                sd3Var.f = 0;
                sd3Var.d(m88Var.a, 0, min, false);
                int i = m88Var.b;
                int i2 = m88Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (r89.b(i2, m88Var.a) == 442) {
                        m88Var.N(i2 + 4);
                        long c = r89.c(m88Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                r89Var.h = j4;
                r89Var.f = true;
                return 0;
            }
            if (r89Var.h == -9223372036854775807L) {
                r89Var.a((sd3) ab4Var);
                return 0;
            }
            if (r89Var.e) {
                long j7 = r89Var.g;
                if (j7 == -9223372036854775807L) {
                    r89Var.a((sd3) ab4Var);
                    return 0;
                }
                r89Var.i = w5cVar.c(r89Var.h) - w5cVar.b(j7);
                r89Var.a((sd3) ab4Var);
                return 0;
            }
            sd3 sd3Var2 = (sd3) ab4Var;
            int min2 = (int) Math.min(20000L, sd3Var2.c);
            if (sd3Var2.d != 0) {
                b31Var.a = 0L;
                return 1;
            }
            m88Var.K(min2);
            sd3Var2.f = 0;
            sd3Var2.d(m88Var.a, 0, min2, false);
            int i3 = m88Var.b;
            int i4 = m88Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (r89.b(i3, m88Var.a) == 442) {
                    m88Var.N(i3 + 4);
                    long c2 = r89.c(m88Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            r89Var.g = j4;
            r89Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = r89Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                yn4 yn4Var = new yn4(new gpe(), new fn4(w5cVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = yn4Var;
                this.j.u0(yn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.u0(new zd0(j8));
            }
        }
        yn4 yn4Var2 = this.i;
        if (yn4Var2 != null && yn4Var2.c != null) {
            return yn4Var2.a((sd3) ab4Var, b31Var);
        }
        sd3 sd3Var3 = (sd3) ab4Var;
        sd3Var3.f = r2;
        long e = j3 != -1 ? j3 - sd3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        m88 m88Var2 = this.c;
        if (!sd3Var3.d(m88Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        m88Var2.N(r2);
        int m = m88Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            sd3Var3.d(m88Var2.a, r2, 10, r2);
            m88Var2.N(9);
            sd3Var3.m((m88Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            sd3Var3.d(m88Var2.a, r2, 2, r2);
            m88Var2.N(r2);
            sd3Var3.m(m88Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            sd3Var3.m(r3, r2);
            return r2;
        }
        int i5 = m & xw7.d4;
        SparseArray sparseArray = this.b;
        s89 s89Var = (s89) sparseArray.get(i5);
        if (!this.e) {
            if (s89Var == null) {
                if (i5 == 189) {
                    dy3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = sd3Var3.d;
                } else if ((m & xw7.A3) == 192) {
                    dy3Var = new tp7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = sd3Var3.d;
                } else if ((m & xw7.P3) == 224) {
                    dy3Var = new wk5(null, "video/mp2p");
                    this.g = r3;
                    this.h = sd3Var3.d;
                } else {
                    dy3Var = null;
                }
                if (dy3Var != null) {
                    dy3Var.h(this.j, new ljc(i5, 256));
                    s89Var = new s89(dy3Var, this.a);
                    sparseArray.put(i5, s89Var);
                }
            }
            if (sd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.j0();
            }
        }
        sd3Var3.d(m88Var2.a, r2, 2, r2);
        m88Var2.N(r2);
        int H = m88Var2.H() + 6;
        if (s89Var == null) {
            sd3Var3.m(H, r2);
            return r2;
        }
        m88Var2.K(H);
        sd3Var3.c(m88Var2.a, r2, H, r2);
        m88Var2.N(6);
        dy3 dy3Var2 = s89Var.a;
        jf1 jf1Var = s89Var.c;
        m88Var2.k(r2, 3, jf1Var.b);
        jf1Var.l(r2);
        jf1Var.n(8);
        s89Var.d = jf1Var.e();
        s89Var.e = jf1Var.e();
        jf1Var.n(6);
        m88Var2.k(r2, jf1Var.f(8), jf1Var.b);
        jf1Var.l(r2);
        w5c w5cVar2 = s89Var.b;
        if (s89Var.d) {
            jf1Var.n(4);
            jf1Var.n(r3);
            jf1Var.n(r3);
            long f = (jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15);
            jf1Var.n(r3);
            if (!s89Var.f && s89Var.e) {
                jf1Var.n(4);
                jf1Var.n(r3);
                jf1Var.n(r3);
                jf1Var.n(r3);
                w5cVar2.b((jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15));
                s89Var.f = r3;
            }
            j2 = w5cVar2.b(f);
        } else {
            j2 = j;
        }
        dy3Var2.g(4, j2);
        dy3Var2.b(m88Var2);
        dy3Var2.e();
        m88Var2.M(m88Var2.a.length);
        return r2;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        byte[] bArr = new byte[14];
        sd3 sd3Var = (sd3) ab4Var;
        sd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            sd3Var.a(bArr[13] & 7, false);
            sd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        w5c w5cVar = this.a;
        boolean z = w5cVar.e() == -9223372036854775807L;
        if (!z) {
            long d = w5cVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            w5cVar.g(j2);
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
            s89 s89Var = (s89) sparseArray.valueAt(i);
            s89Var.f = false;
            s89Var.a.d();
            i++;
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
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
            ((s89) sparseArray.valueAt(i)).a.f();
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
