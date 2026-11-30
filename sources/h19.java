// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h19 implements p84 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public el4 i;
    public r84 j;
    public boolean k;
    public final rwb a = new rwb(0);
    public final i18 c = new i18(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final f19 d = new f19((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        mv3 mv3Var;
        f19 f19Var = this.d;
        rwb rwbVar = f19Var.b;
        this.j.getClass();
        long j3 = ((ob3) q84Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !f19Var.d) {
            i18 i18Var = f19Var.c;
            if (!f19Var.f) {
                ob3 ob3Var = (ob3) q84Var;
                long j5 = ob3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (ob3Var.d != j6) {
                    w11Var.a = j6;
                    return 1;
                }
                i18Var.K(min);
                ob3Var.f = 0;
                ob3Var.d(i18Var.a, 0, min, false);
                int i = i18Var.b;
                int i2 = i18Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (f19.b(i2, i18Var.a) == 442) {
                        i18Var.N(i2 + 4);
                        long c = f19.c(i18Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                f19Var.h = j4;
                f19Var.f = true;
                return 0;
            }
            if (f19Var.h == -9223372036854775807L) {
                f19Var.a((ob3) q84Var);
                return 0;
            }
            if (f19Var.e) {
                long j7 = f19Var.g;
                if (j7 == -9223372036854775807L) {
                    f19Var.a((ob3) q84Var);
                    return 0;
                }
                f19Var.i = rwbVar.c(f19Var.h) - rwbVar.b(j7);
                f19Var.a((ob3) q84Var);
                return 0;
            }
            ob3 ob3Var2 = (ob3) q84Var;
            int min2 = (int) Math.min(20000L, ob3Var2.c);
            if (ob3Var2.d != 0) {
                w11Var.a = 0L;
                return 1;
            }
            i18Var.K(min2);
            ob3Var2.f = 0;
            ob3Var2.d(i18Var.a, 0, min2, false);
            int i3 = i18Var.b;
            int i4 = i18Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (f19.b(i3, i18Var.a) == 442) {
                    i18Var.N(i3 + 4);
                    long c2 = f19.c(i18Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            f19Var.g = j4;
            f19Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = f19Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                el4 el4Var = new el4(new jfe(), new ao4(rwbVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = el4Var;
                this.j.m0(el4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new qc0(j8));
            }
        }
        el4 el4Var2 = this.i;
        if (el4Var2 != null && el4Var2.c != null) {
            return el4Var2.a((ob3) q84Var, w11Var);
        }
        ob3 ob3Var3 = (ob3) q84Var;
        ob3Var3.f = r2;
        long e = j3 != -1 ? j3 - ob3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        i18 i18Var2 = this.c;
        if (!ob3Var3.d(i18Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        i18Var2.N(r2);
        int m = i18Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            ob3Var3.d(i18Var2.a, r2, 10, r2);
            i18Var2.N(9);
            ob3Var3.m((i18Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            ob3Var3.d(i18Var2.a, r2, 2, r2);
            i18Var2.N(r2);
            ob3Var3.m(i18Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            ob3Var3.m(r3, r2);
            return r2;
        }
        int i5 = m & lq7.d4;
        SparseArray sparseArray = this.b;
        g19 g19Var = (g19) sparseArray.get(i5);
        if (!this.e) {
            if (g19Var == null) {
                if (i5 == 189) {
                    mv3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = ob3Var3.d;
                } else if ((m & lq7.A3) == 192) {
                    mv3Var = new nk7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = ob3Var3.d;
                } else if ((m & lq7.O3) == 224) {
                    mv3Var = new bg5(null, "video/mp2p");
                    this.g = r3;
                    this.h = ob3Var3.d;
                } else {
                    mv3Var = null;
                }
                if (mv3Var != null) {
                    mv3Var.h(this.j, new iac(i5, 256));
                    g19Var = new g19(mv3Var, this.a);
                    sparseArray.put(i5, g19Var);
                }
            }
            if (ob3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.C();
            }
        }
        ob3Var3.d(i18Var2.a, r2, 2, r2);
        i18Var2.N(r2);
        int H = i18Var2.H() + 6;
        if (g19Var == null) {
            ob3Var3.m(H, r2);
            return r2;
        }
        i18Var2.K(H);
        ob3Var3.c(i18Var2.a, r2, H, r2);
        i18Var2.N(6);
        mv3 mv3Var2 = g19Var.a;
        ae1 ae1Var = g19Var.c;
        i18Var2.k(r2, 3, ae1Var.b);
        ae1Var.l(r2);
        ae1Var.n(8);
        g19Var.d = ae1Var.e();
        g19Var.e = ae1Var.e();
        ae1Var.n(6);
        i18Var2.k(r2, ae1Var.f(8), ae1Var.b);
        ae1Var.l(r2);
        rwb rwbVar2 = g19Var.b;
        if (g19Var.d) {
            ae1Var.n(4);
            ae1Var.n(r3);
            ae1Var.n(r3);
            long f = (ae1Var.f(3) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15);
            ae1Var.n(r3);
            if (!g19Var.f && g19Var.e) {
                ae1Var.n(4);
                ae1Var.n(r3);
                ae1Var.n(r3);
                ae1Var.n(r3);
                rwbVar2.b((ae1Var.f(3) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15));
                g19Var.f = r3;
            }
            j2 = rwbVar2.b(f);
        } else {
            j2 = j;
        }
        mv3Var2.g(4, j2);
        mv3Var2.b(i18Var2);
        mv3Var2.e();
        i18Var2.M(i18Var2.a.length);
        return r2;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        byte[] bArr = new byte[14];
        ob3 ob3Var = (ob3) q84Var;
        ob3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ob3Var.a(bArr[13] & 7, false);
            ob3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        rwb rwbVar = this.a;
        boolean z = rwbVar.e() == -9223372036854775807L;
        if (!z) {
            long d = rwbVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            rwbVar.g(j2);
        }
        el4 el4Var = this.i;
        if (el4Var != null) {
            el4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            g19 g19Var = (g19) sparseArray.valueAt(i);
            g19Var.f = false;
            g19Var.a.d();
            i++;
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.j = r84Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((g19) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
