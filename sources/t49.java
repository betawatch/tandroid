// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t49 implements ia4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public hn4 i;
    public ka4 j;
    public boolean k;
    public final o0c a = new o0c(0);
    public final r48 c = new r48(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final r49 d = new r49((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        jx3 jx3Var;
        r49 r49Var = this.d;
        o0c o0cVar = r49Var.b;
        this.j.getClass();
        long j3 = ((hd3) ja4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !r49Var.d) {
            r48 r48Var = r49Var.c;
            if (!r49Var.f) {
                hd3 hd3Var = (hd3) ja4Var;
                long j5 = hd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (hd3Var.d != j6) {
                    z21Var.a = j6;
                    return 1;
                }
                r48Var.K(min);
                hd3Var.f = 0;
                hd3Var.d(r48Var.a, 0, min, false);
                int i = r48Var.b;
                int i2 = r48Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (r49.b(i2, r48Var.a) == 442) {
                        r48Var.N(i2 + 4);
                        long c = r49.c(r48Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                r49Var.h = j4;
                r49Var.f = true;
                return 0;
            }
            if (r49Var.h == -9223372036854775807L) {
                r49Var.a((hd3) ja4Var);
                return 0;
            }
            if (r49Var.e) {
                long j7 = r49Var.g;
                if (j7 == -9223372036854775807L) {
                    r49Var.a((hd3) ja4Var);
                    return 0;
                }
                r49Var.i = o0cVar.c(r49Var.h) - o0cVar.b(j7);
                r49Var.a((hd3) ja4Var);
                return 0;
            }
            hd3 hd3Var2 = (hd3) ja4Var;
            int min2 = (int) Math.min(20000L, hd3Var2.c);
            if (hd3Var2.d != 0) {
                z21Var.a = 0L;
                return 1;
            }
            r48Var.K(min2);
            hd3Var2.f = 0;
            hd3Var2.d(r48Var.a, 0, min2, false);
            int i3 = r48Var.b;
            int i4 = r48Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (r49.b(i3, r48Var.a) == 442) {
                    r48Var.N(i3 + 4);
                    long c2 = r49.c(r48Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            r49Var.g = j4;
            r49Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = r49Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                hn4 hn4Var = new hn4(new fje(), new et4(o0cVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = hn4Var;
                this.j.l0(hn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.l0(new td0(j8));
            }
        }
        hn4 hn4Var2 = this.i;
        if (hn4Var2 != null && hn4Var2.c != null) {
            return hn4Var2.a((hd3) ja4Var, z21Var);
        }
        hd3 hd3Var3 = (hd3) ja4Var;
        hd3Var3.f = r2;
        long f = j3 != -1 ? j3 - hd3Var3.f() : -1L;
        if (f != -1 && f < 4) {
            g();
            return -1;
        }
        r48 r48Var2 = this.c;
        if (!hd3Var3.d(r48Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        r48Var2.N(r2);
        int m = r48Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            hd3Var3.d(r48Var2.a, r2, 10, r2);
            r48Var2.N(9);
            hd3Var3.l((r48Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            hd3Var3.d(r48Var2.a, r2, 2, r2);
            r48Var2.N(r2);
            hd3Var3.l(r48Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            hd3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & yt7.d4;
        SparseArray sparseArray = this.b;
        s49 s49Var = (s49) sparseArray.get(i5);
        if (!this.e) {
            if (s49Var == null) {
                if (i5 == 189) {
                    jx3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = hd3Var3.d;
                } else if ((m & yt7.A3) == 192) {
                    jx3Var = new vm7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = hd3Var3.d;
                } else if ((m & yt7.O3) == 224) {
                    jx3Var = new ii5(null, "video/mp2p");
                    this.g = r3;
                    this.h = hd3Var3.d;
                } else {
                    jx3Var = null;
                }
                if (jx3Var != null) {
                    jx3Var.h(this.j, new eec(i5, 256));
                    s49Var = new s49(jx3Var, this.a);
                    sparseArray.put(i5, s49Var);
                }
            }
            if (hd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.B();
            }
        }
        hd3Var3.d(r48Var2.a, r2, 2, r2);
        r48Var2.N(r2);
        int H = r48Var2.H() + 6;
        if (s49Var == null) {
            hd3Var3.l(H, r2);
            return r2;
        }
        r48Var2.K(H);
        hd3Var3.c(r48Var2.a, r2, H, r2);
        r48Var2.N(6);
        jx3 jx3Var2 = s49Var.a;
        ef1 ef1Var = s49Var.c;
        r48Var2.k(r2, 3, ef1Var.b);
        ef1Var.l(r2);
        ef1Var.n(8);
        s49Var.d = ef1Var.e();
        s49Var.e = ef1Var.e();
        ef1Var.n(6);
        r48Var2.k(r2, ef1Var.f(8), ef1Var.b);
        ef1Var.l(r2);
        o0c o0cVar2 = s49Var.b;
        if (s49Var.d) {
            ef1Var.n(4);
            ef1Var.n(r3);
            ef1Var.n(r3);
            long f2 = (ef1Var.f(3) << 30) | (ef1Var.f(15) << 15) | ef1Var.f(15);
            ef1Var.n(r3);
            if (!s49Var.f && s49Var.e) {
                ef1Var.n(4);
                ef1Var.n(r3);
                ef1Var.n(r3);
                ef1Var.n(r3);
                o0cVar2.b((ef1Var.f(3) << 30) | (ef1Var.f(15) << 15) | ef1Var.f(15));
                s49Var.f = r3;
            }
            j2 = o0cVar2.b(f2);
        } else {
            j2 = j;
        }
        jx3Var2.g(4, j2);
        jx3Var2.b(r48Var2);
        jx3Var2.e();
        r48Var2.M(r48Var2.a.length);
        return r2;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        byte[] bArr = new byte[14];
        hd3 hd3Var = (hd3) ja4Var;
        hd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            hd3Var.a(bArr[13] & 7, false);
            hd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        o0c o0cVar = this.a;
        boolean z = o0cVar.e() == -9223372036854775807L;
        if (!z) {
            long d = o0cVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            o0cVar.g(j2);
        }
        hn4 hn4Var = this.i;
        if (hn4Var != null) {
            hn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            s49 s49Var = (s49) sparseArray.valueAt(i);
            s49Var.f = false;
            s49Var.a.d();
            i++;
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.j = ka4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((s49) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
