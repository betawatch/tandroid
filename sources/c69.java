// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c69 implements ma4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public ln4 i;
    public oa4 j;
    public boolean k;
    public final i1c a = new i1c(0);
    public final z58 c = new z58(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final a69 d = new a69((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        nx3 nx3Var;
        a69 a69Var = this.d;
        i1c i1cVar = a69Var.b;
        this.j.getClass();
        long j3 = ((md3) na4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !a69Var.d) {
            z58 z58Var = a69Var.c;
            if (!a69Var.f) {
                md3 md3Var = (md3) na4Var;
                long j5 = md3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (md3Var.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                z58Var.K(min);
                md3Var.f = 0;
                md3Var.d(z58Var.a, 0, min, false);
                int i = z58Var.b;
                int i2 = z58Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (a69.b(i2, z58Var.a) == 442) {
                        z58Var.N(i2 + 4);
                        long c = a69.c(z58Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                a69Var.h = j4;
                a69Var.f = true;
                return 0;
            }
            if (a69Var.h == -9223372036854775807L) {
                a69Var.a((md3) na4Var);
                return 0;
            }
            if (a69Var.e) {
                long j7 = a69Var.g;
                if (j7 == -9223372036854775807L) {
                    a69Var.a((md3) na4Var);
                    return 0;
                }
                a69Var.i = i1cVar.c(a69Var.h) - i1cVar.b(j7);
                a69Var.a((md3) na4Var);
                return 0;
            }
            md3 md3Var2 = (md3) na4Var;
            int min2 = (int) Math.min(20000L, md3Var2.c);
            if (md3Var2.d != 0) {
                e31Var.a = 0L;
                return 1;
            }
            z58Var.K(min2);
            md3Var2.f = 0;
            md3Var2.d(z58Var.a, 0, min2, false);
            int i3 = z58Var.b;
            int i4 = z58Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (a69.b(i3, z58Var.a) == 442) {
                    z58Var.N(i3 + 4);
                    long c2 = a69.c(z58Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            a69Var.g = j4;
            a69Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = a69Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                ln4 ln4Var = new ln4(new yje(), new kt4(i1cVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = ln4Var;
                this.j.x0(ln4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.x0(new yd0(j8));
            }
        }
        ln4 ln4Var2 = this.i;
        if (ln4Var2 != null && ln4Var2.c != null) {
            return ln4Var2.a((md3) na4Var, e31Var);
        }
        md3 md3Var3 = (md3) na4Var;
        md3Var3.f = r2;
        long f = j3 != -1 ? j3 - md3Var3.f() : -1L;
        if (f != -1 && f < 4) {
            g();
            return -1;
        }
        z58 z58Var2 = this.c;
        if (!md3Var3.d(z58Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        z58Var2.N(r2);
        int m = z58Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            md3Var3.d(z58Var2.a, r2, 10, r2);
            z58Var2.N(9);
            md3Var3.l((z58Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            md3Var3.d(z58Var2.a, r2, 2, r2);
            z58Var2.N(r2);
            md3Var3.l(z58Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            md3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & dv7.d4;
        SparseArray sparseArray = this.b;
        b69 b69Var = (b69) sparseArray.get(i5);
        if (!this.e) {
            if (b69Var == null) {
                if (i5 == 189) {
                    nx3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = md3Var3.d;
                } else if ((m & dv7.A3) == 192) {
                    nx3Var = new bo7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = md3Var3.d;
                } else if ((m & dv7.O3) == 224) {
                    nx3Var = new mj5(null, "video/mp2p");
                    this.g = r3;
                    this.h = md3Var3.d;
                } else {
                    nx3Var = null;
                }
                if (nx3Var != null) {
                    nx3Var.h(this.j, new yec(i5, 256));
                    b69Var = new b69(nx3Var, this.a);
                    sparseArray.put(i5, b69Var);
                }
            }
            if (md3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.A();
            }
        }
        md3Var3.d(z58Var2.a, r2, 2, r2);
        z58Var2.N(r2);
        int H = z58Var2.H() + 6;
        if (b69Var == null) {
            md3Var3.l(H, r2);
            return r2;
        }
        z58Var2.K(H);
        md3Var3.c(z58Var2.a, r2, H, r2);
        z58Var2.N(6);
        nx3 nx3Var2 = b69Var.a;
        kf1 kf1Var = b69Var.c;
        z58Var2.k(r2, 3, kf1Var.b);
        kf1Var.l(r2);
        kf1Var.n(8);
        b69Var.d = kf1Var.e();
        b69Var.e = kf1Var.e();
        kf1Var.n(6);
        z58Var2.k(r2, kf1Var.f(8), kf1Var.b);
        kf1Var.l(r2);
        i1c i1cVar2 = b69Var.b;
        if (b69Var.d) {
            kf1Var.n(4);
            kf1Var.n(r3);
            kf1Var.n(r3);
            long f2 = (kf1Var.f(3) << 30) | (kf1Var.f(15) << 15) | kf1Var.f(15);
            kf1Var.n(r3);
            if (!b69Var.f && b69Var.e) {
                kf1Var.n(4);
                kf1Var.n(r3);
                kf1Var.n(r3);
                kf1Var.n(r3);
                i1cVar2.b((kf1Var.f(3) << 30) | (kf1Var.f(15) << 15) | kf1Var.f(15));
                b69Var.f = r3;
            }
            j2 = i1cVar2.b(f2);
        } else {
            j2 = j;
        }
        nx3Var2.g(4, j2);
        nx3Var2.b(z58Var2);
        nx3Var2.e();
        z58Var2.M(z58Var2.a.length);
        return r2;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        byte[] bArr = new byte[14];
        md3 md3Var = (md3) na4Var;
        md3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            md3Var.a(bArr[13] & 7, false);
            md3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        i1c i1cVar = this.a;
        boolean z = i1cVar.e() == -9223372036854775807L;
        if (!z) {
            long d = i1cVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            i1cVar.g(j2);
        }
        ln4 ln4Var = this.i;
        if (ln4Var != null) {
            ln4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            b69 b69Var = (b69) sparseArray.valueAt(i);
            b69Var.f = false;
            b69Var.a.d();
            i++;
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.j = oa4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((b69) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
