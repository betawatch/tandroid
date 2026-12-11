// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s59 implements la4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public kn4 i;
    public na4 j;
    public boolean k;
    public final d1c a = new d1c(0);
    public final o58 c = new o58(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final q59 d = new q59((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        lx3 lx3Var;
        q59 q59Var = this.d;
        d1c d1cVar = q59Var.b;
        this.j.getClass();
        long j3 = ((kd3) ma4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !q59Var.d) {
            o58 o58Var = q59Var.c;
            if (!q59Var.f) {
                kd3 kd3Var = (kd3) ma4Var;
                long j5 = kd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (kd3Var.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                o58Var.K(min);
                kd3Var.f = 0;
                kd3Var.d(o58Var.a, 0, min, false);
                int i = o58Var.b;
                int i2 = o58Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (q59.b(i2, o58Var.a) == 442) {
                        o58Var.N(i2 + 4);
                        long c = q59.c(o58Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                q59Var.h = j4;
                q59Var.f = true;
                return 0;
            }
            if (q59Var.h == -9223372036854775807L) {
                q59Var.a((kd3) ma4Var);
                return 0;
            }
            if (q59Var.e) {
                long j7 = q59Var.g;
                if (j7 == -9223372036854775807L) {
                    q59Var.a((kd3) ma4Var);
                    return 0;
                }
                q59Var.i = d1cVar.c(q59Var.h) - d1cVar.b(j7);
                q59Var.a((kd3) ma4Var);
                return 0;
            }
            kd3 kd3Var2 = (kd3) ma4Var;
            int min2 = (int) Math.min(20000L, kd3Var2.c);
            if (kd3Var2.d != 0) {
                e31Var.a = 0L;
                return 1;
            }
            o58Var.K(min2);
            kd3Var2.f = 0;
            kd3Var2.d(o58Var.a, 0, min2, false);
            int i3 = o58Var.b;
            int i4 = o58Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (q59.b(i3, o58Var.a) == 442) {
                    o58Var.N(i3 + 4);
                    long c2 = q59.c(o58Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            q59Var.g = j4;
            q59Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = q59Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                kn4 kn4Var = new kn4(new rje(), new it4(d1cVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = kn4Var;
                this.j.Q0(kn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.Q0(new yd0(j8));
            }
        }
        kn4 kn4Var2 = this.i;
        if (kn4Var2 != null && kn4Var2.c != null) {
            return kn4Var2.a((kd3) ma4Var, e31Var);
        }
        kd3 kd3Var3 = (kd3) ma4Var;
        kd3Var3.f = r2;
        long f = j3 != -1 ? j3 - kd3Var3.f() : -1L;
        if (f != -1 && f < 4) {
            g();
            return -1;
        }
        o58 o58Var2 = this.c;
        if (!kd3Var3.d(o58Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        o58Var2.N(r2);
        int m = o58Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            kd3Var3.d(o58Var2.a, r2, 10, r2);
            o58Var2.N(9);
            kd3Var3.l((o58Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            kd3Var3.d(o58Var2.a, r2, 2, r2);
            o58Var2.N(r2);
            kd3Var3.l(o58Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            kd3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & ru7.d4;
        SparseArray sparseArray = this.b;
        r59 r59Var = (r59) sparseArray.get(i5);
        if (!this.e) {
            if (r59Var == null) {
                if (i5 == 189) {
                    lx3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = kd3Var3.d;
                } else if ((m & ru7.A3) == 192) {
                    lx3Var = new on7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = kd3Var3.d;
                } else if ((m & ru7.O3) == 224) {
                    lx3Var = new lj5(null, "video/mp2p");
                    this.g = r3;
                    this.h = kd3Var3.d;
                } else {
                    lx3Var = null;
                }
                if (lx3Var != null) {
                    lx3Var.h(this.j, new tec(i5, 256));
                    r59Var = new r59(lx3Var, this.a);
                    sparseArray.put(i5, r59Var);
                }
            }
            if (kd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.B();
            }
        }
        kd3Var3.d(o58Var2.a, r2, 2, r2);
        o58Var2.N(r2);
        int H = o58Var2.H() + 6;
        if (r59Var == null) {
            kd3Var3.l(H, r2);
            return r2;
        }
        o58Var2.K(H);
        kd3Var3.c(o58Var2.a, r2, H, r2);
        o58Var2.N(6);
        lx3 lx3Var2 = r59Var.a;
        jf1 jf1Var = r59Var.c;
        o58Var2.k(r2, 3, jf1Var.b);
        jf1Var.l(r2);
        jf1Var.n(8);
        r59Var.d = jf1Var.e();
        r59Var.e = jf1Var.e();
        jf1Var.n(6);
        o58Var2.k(r2, jf1Var.f(8), jf1Var.b);
        jf1Var.l(r2);
        d1c d1cVar2 = r59Var.b;
        if (r59Var.d) {
            jf1Var.n(4);
            jf1Var.n(r3);
            jf1Var.n(r3);
            long f2 = (jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15);
            jf1Var.n(r3);
            if (!r59Var.f && r59Var.e) {
                jf1Var.n(4);
                jf1Var.n(r3);
                jf1Var.n(r3);
                jf1Var.n(r3);
                d1cVar2.b((jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15));
                r59Var.f = r3;
            }
            j2 = d1cVar2.b(f2);
        } else {
            j2 = j;
        }
        lx3Var2.g(4, j2);
        lx3Var2.b(o58Var2);
        lx3Var2.e();
        o58Var2.M(o58Var2.a.length);
        return r2;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        byte[] bArr = new byte[14];
        kd3 kd3Var = (kd3) ma4Var;
        kd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            kd3Var.a(bArr[13] & 7, false);
            kd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        d1c d1cVar = this.a;
        boolean z = d1cVar.e() == -9223372036854775807L;
        if (!z) {
            long d = d1cVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            d1cVar.g(j2);
        }
        kn4 kn4Var = this.i;
        if (kn4Var != null) {
            kn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            r59 r59Var = (r59) sparseArray.valueAt(i);
            r59Var.f = false;
            r59Var.a.d();
            i++;
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.j = na4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((r59) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
