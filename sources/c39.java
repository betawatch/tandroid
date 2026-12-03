// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class c39 implements fa4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public wm4 i;
    public ha4 j;
    public boolean k;
    public final ryb a = new ryb(0);
    public final d38 c = new d38(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final a39 d = new a39((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // fa4
    public final int b(ga4 ga4Var, u21 u21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        ex3 ex3Var;
        a39 a39Var = this.d;
        ryb rybVar = a39Var.b;
        this.j.getClass();
        long j3 = ((cd3) ga4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !a39Var.d) {
            d38 d38Var = a39Var.c;
            if (!a39Var.f) {
                cd3 cd3Var = (cd3) ga4Var;
                long j5 = cd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (cd3Var.d != j6) {
                    u21Var.a = j6;
                    return 1;
                }
                d38Var.K(min);
                cd3Var.f = 0;
                cd3Var.d(d38Var.a, 0, min, false);
                int i = d38Var.b;
                int i2 = d38Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (a39.b(i2, d38Var.a) == 442) {
                        d38Var.N(i2 + 4);
                        long c = a39.c(d38Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                a39Var.h = j4;
                a39Var.f = true;
                return 0;
            }
            if (a39Var.h == -9223372036854775807L) {
                a39Var.a((cd3) ga4Var);
                return 0;
            }
            if (a39Var.e) {
                long j7 = a39Var.g;
                if (j7 == -9223372036854775807L) {
                    a39Var.a((cd3) ga4Var);
                    return 0;
                }
                a39Var.i = rybVar.c(a39Var.h) - rybVar.b(j7);
                a39Var.a((cd3) ga4Var);
                return 0;
            }
            cd3 cd3Var2 = (cd3) ga4Var;
            int min2 = (int) Math.min(20000L, cd3Var2.c);
            if (cd3Var2.d != 0) {
                u21Var.a = 0L;
                return 1;
            }
            d38Var.K(min2);
            cd3Var2.f = 0;
            cd3Var2.d(d38Var.a, 0, min2, false);
            int i3 = d38Var.b;
            int i4 = d38Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (a39.b(i3, d38Var.a) == 442) {
                    d38Var.N(i3 + 4);
                    long c2 = a39.c(d38Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            a39Var.g = j4;
            a39Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = a39Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                wm4 wm4Var = new wm4(new khe(), new em4(rybVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = wm4Var;
                this.j.m0(wm4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new od0(j8));
            }
        }
        wm4 wm4Var2 = this.i;
        if (wm4Var2 != null && wm4Var2.c != null) {
            return wm4Var2.a((cd3) ga4Var, u21Var);
        }
        cd3 cd3Var3 = (cd3) ga4Var;
        cd3Var3.f = r2;
        long e = j3 != -1 ? j3 - cd3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        d38 d38Var2 = this.c;
        if (!cd3Var3.d(d38Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        d38Var2.N(r2);
        int m = d38Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            cd3Var3.d(d38Var2.a, r2, 10, r2);
            d38Var2.N(9);
            cd3Var3.l((d38Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            cd3Var3.d(d38Var2.a, r2, 2, r2);
            d38Var2.N(r2);
            cd3Var3.l(d38Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            cd3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & es7.d4;
        SparseArray sparseArray = this.b;
        b39 b39Var = (b39) sparseArray.get(i5);
        if (!this.e) {
            if (b39Var == null) {
                if (i5 == 189) {
                    ex3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = cd3Var3.d;
                } else if ((m & es7.A3) == 192) {
                    ex3Var = new em7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = cd3Var3.d;
                } else if ((m & es7.O3) == 224) {
                    ex3Var = new uh5(null, "video/mp2p");
                    this.g = r3;
                    this.h = cd3Var3.d;
                } else {
                    ex3Var = null;
                }
                if (ex3Var != null) {
                    ex3Var.h(this.j, new jcc(i5, 256));
                    b39Var = new b39(ex3Var, this.a);
                    sparseArray.put(i5, b39Var);
                }
            }
            if (cd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.B();
            }
        }
        cd3Var3.d(d38Var2.a, r2, 2, r2);
        d38Var2.N(r2);
        int H = d38Var2.H() + 6;
        if (b39Var == null) {
            cd3Var3.l(H, r2);
            return r2;
        }
        d38Var2.K(H);
        cd3Var3.c(d38Var2.a, r2, H, r2);
        d38Var2.N(6);
        ex3 ex3Var2 = b39Var.a;
        af1 af1Var = b39Var.c;
        d38Var2.k(r2, 3, af1Var.b);
        af1Var.l(r2);
        af1Var.n(8);
        b39Var.d = af1Var.e();
        b39Var.e = af1Var.e();
        af1Var.n(6);
        d38Var2.k(r2, af1Var.f(8), af1Var.b);
        af1Var.l(r2);
        ryb rybVar2 = b39Var.b;
        if (b39Var.d) {
            af1Var.n(4);
            af1Var.n(r3);
            af1Var.n(r3);
            long f = (af1Var.f(3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15);
            af1Var.n(r3);
            if (!b39Var.f && b39Var.e) {
                af1Var.n(4);
                af1Var.n(r3);
                af1Var.n(r3);
                af1Var.n(r3);
                rybVar2.b((af1Var.f(3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15));
                b39Var.f = r3;
            }
            j2 = rybVar2.b(f);
        } else {
            j2 = j;
        }
        ex3Var2.g(4, j2);
        ex3Var2.b(d38Var2);
        ex3Var2.e();
        d38Var2.M(d38Var2.a.length);
        return r2;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        byte[] bArr = new byte[14];
        cd3 cd3Var = (cd3) ga4Var;
        cd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            cd3Var.a(bArr[13] & 7, false);
            cd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        ryb rybVar = this.a;
        boolean z = rybVar.e() == -9223372036854775807L;
        if (!z) {
            long d = rybVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            rybVar.g(j2);
        }
        wm4 wm4Var = this.i;
        if (wm4Var != null) {
            wm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            b39 b39Var = (b39) sparseArray.valueAt(i);
            b39Var.f = false;
            b39Var.a.d();
            i++;
        }
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.j = ha4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((b39) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
