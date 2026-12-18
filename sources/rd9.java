// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rd9 implements pe4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public tr4 i;
    public re4 j;
    public boolean k;
    public final pbc a = new pbc(0);
    public final jd8 c = new jd8(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final pd9 d = new pd9((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // pe4
    public final int b(qe4 qe4Var, w31 w31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        x04 x04Var;
        pd9 pd9Var = this.d;
        pbc pbcVar = pd9Var.b;
        this.j.getClass();
        long j3 = ((tf3) qe4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !pd9Var.d) {
            jd8 jd8Var = pd9Var.c;
            if (!pd9Var.f) {
                tf3 tf3Var = (tf3) qe4Var;
                long j5 = tf3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (tf3Var.d != j6) {
                    w31Var.a = j6;
                    return 1;
                }
                jd8Var.K(min);
                tf3Var.f = 0;
                tf3Var.l(jd8Var.a, 0, min, false);
                int i = jd8Var.b;
                int i2 = jd8Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (pd9.b(i2, jd8Var.a) == 442) {
                        jd8Var.N(i2 + 4);
                        long c = pd9.c(jd8Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                pd9Var.h = j4;
                pd9Var.f = true;
                return 0;
            }
            if (pd9Var.h == -9223372036854775807L) {
                pd9Var.a((tf3) qe4Var);
                return 0;
            }
            if (pd9Var.e) {
                long j7 = pd9Var.g;
                if (j7 == -9223372036854775807L) {
                    pd9Var.a((tf3) qe4Var);
                    return 0;
                }
                pd9Var.i = pbcVar.c(pd9Var.h) - pbcVar.b(j7);
                pd9Var.a((tf3) qe4Var);
                return 0;
            }
            tf3 tf3Var2 = (tf3) qe4Var;
            int min2 = (int) Math.min(20000L, tf3Var2.c);
            if (tf3Var2.d != 0) {
                w31Var.a = 0L;
                return 1;
            }
            jd8Var.K(min2);
            tf3Var2.f = 0;
            tf3Var2.l(jd8Var.a, 0, min2, false);
            int i3 = jd8Var.b;
            int i4 = jd8Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (pd9.b(i3, jd8Var.a) == 442) {
                    jd8Var.N(i3 + 4);
                    long c2 = pd9.c(jd8Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            pd9Var.g = j4;
            pd9Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = pd9Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                tr4 tr4Var = new tr4(new e4g((byte) 14), new lu4(pbcVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = tr4Var;
                this.j.S1(tr4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.S1(new ke0(j8));
            }
        }
        tr4 tr4Var2 = this.i;
        if (tr4Var2 != null && tr4Var2.c != null) {
            return tr4Var2.a((tf3) qe4Var, w31Var);
        }
        tf3 tf3Var3 = (tf3) qe4Var;
        tf3Var3.f = r2;
        long m = j3 != -1 ? j3 - tf3Var3.m() : -1L;
        if (m != -1 && m < 4) {
            g();
            return -1;
        }
        jd8 jd8Var2 = this.c;
        if (!tf3Var3.l(jd8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        jd8Var2.N(r2);
        int m2 = jd8Var2.m();
        if (m2 == 441) {
            g();
            return -1;
        }
        if (m2 == 442) {
            tf3Var3.l(jd8Var2.a, r2, 10, r2);
            jd8Var2.N(9);
            tf3Var3.h((jd8Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m2 == 443) {
            tf3Var3.l(jd8Var2.a, r2, 2, r2);
            jd8Var2.N(r2);
            tf3Var3.h(jd8Var2.H() + 6, r2);
            return r2;
        }
        if (((m2 & (-256)) >> 8) != r3) {
            tf3Var3.h(r3, r2);
            return r2;
        }
        int i5 = m2 & v18.d4;
        SparseArray sparseArray = this.b;
        qd9 qd9Var = (qd9) sparseArray.get(i5);
        if (!this.e) {
            if (qd9Var == null) {
                if (i5 == 189) {
                    x04Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = tf3Var3.d;
                } else if ((m2 & v18.A3) == 192) {
                    x04Var = new mu7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = tf3Var3.d;
                } else if ((m2 & 240) == 224) {
                    x04Var = new dp5(null, "video/mp2p");
                    this.g = r3;
                    this.h = tf3Var3.d;
                } else {
                    x04Var = null;
                }
                if (x04Var != null) {
                    x04Var.h(this.j, new mpc(i5, 256));
                    qd9Var = new qd9(x04Var, this.a);
                    sparseArray.put(i5, qd9Var);
                }
            }
            if (tf3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.E0();
            }
        }
        tf3Var3.l(jd8Var2.a, r2, 2, r2);
        jd8Var2.N(r2);
        int H = jd8Var2.H() + 6;
        if (qd9Var == null) {
            tf3Var3.h(H, r2);
            return r2;
        }
        jd8Var2.K(H);
        tf3Var3.f(jd8Var2.a, r2, H, r2);
        jd8Var2.N(6);
        x04 x04Var2 = qd9Var.a;
        eg1 eg1Var = qd9Var.c;
        jd8Var2.k(r2, 3, eg1Var.b);
        eg1Var.l(r2);
        eg1Var.n(8);
        qd9Var.d = eg1Var.e();
        qd9Var.e = eg1Var.e();
        eg1Var.n(6);
        jd8Var2.k(r2, eg1Var.f(8), eg1Var.b);
        eg1Var.l(r2);
        pbc pbcVar2 = qd9Var.b;
        if (qd9Var.d) {
            eg1Var.n(4);
            eg1Var.n(r3);
            eg1Var.n(r3);
            long f = (eg1Var.f(3) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15);
            eg1Var.n(r3);
            if (!qd9Var.f && qd9Var.e) {
                eg1Var.n(4);
                eg1Var.n(r3);
                eg1Var.n(r3);
                eg1Var.n(r3);
                pbcVar2.b((eg1Var.f(3) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15));
                qd9Var.f = r3;
            }
            j2 = pbcVar2.b(f);
        } else {
            j2 = j;
        }
        x04Var2.g(4, j2);
        x04Var2.b(jd8Var2);
        x04Var2.e();
        jd8Var2.M(jd8Var2.a.length);
        return r2;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        byte[] bArr = new byte[14];
        tf3 tf3Var = (tf3) qe4Var;
        tf3Var.l(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            tf3Var.a(bArr[13] & 7, false);
            tf3Var.l(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        pbc pbcVar = this.a;
        boolean z = pbcVar.e() == -9223372036854775807L;
        if (!z) {
            long d = pbcVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            pbcVar.g(j2);
        }
        tr4 tr4Var = this.i;
        if (tr4Var != null) {
            tr4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            qd9 qd9Var = (qd9) sparseArray.valueAt(i);
            qd9Var.f = false;
            qd9Var.a.d();
            i++;
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.j = re4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((qd9) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
