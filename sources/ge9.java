// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ge9 implements lf4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public qs4 i;
    public nf4 j;
    public boolean k;
    public final lvd a = new lvd(0);
    public final td8 c = new td8(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final ee9 d = new ee9((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        y14 y14Var;
        ee9 ee9Var = this.d;
        lvd lvdVar = ee9Var.b;
        this.j.getClass();
        long j3 = ((og3) mf4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !ee9Var.d) {
            td8 td8Var = ee9Var.c;
            if (!ee9Var.f) {
                og3 og3Var = (og3) mf4Var;
                long j5 = og3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (og3Var.d != j6) {
                    p41Var.a = j6;
                    return 1;
                }
                td8Var.K(min);
                og3Var.f = 0;
                og3Var.e(td8Var.a, 0, min, false);
                int i = td8Var.b;
                int i2 = td8Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (ee9.b(i2, td8Var.a) == 442) {
                        td8Var.N(i2 + 4);
                        long c = ee9.c(td8Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                ee9Var.h = j4;
                ee9Var.f = true;
                return 0;
            }
            if (ee9Var.h == -9223372036854775807L) {
                ee9Var.a((og3) mf4Var);
                return 0;
            }
            if (ee9Var.e) {
                long j7 = ee9Var.g;
                if (j7 == -9223372036854775807L) {
                    ee9Var.a((og3) mf4Var);
                    return 0;
                }
                ee9Var.i = lvdVar.c(ee9Var.h) - lvdVar.b(j7);
                ee9Var.a((og3) mf4Var);
                return 0;
            }
            og3 og3Var2 = (og3) mf4Var;
            int min2 = (int) Math.min(20000L, og3Var2.c);
            if (og3Var2.d != 0) {
                p41Var.a = 0L;
                return 1;
            }
            td8Var.K(min2);
            og3Var2.f = 0;
            og3Var2.e(td8Var.a, 0, min2, false);
            int i3 = td8Var.b;
            int i4 = td8Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (ee9.b(i3, td8Var.a) == 442) {
                    td8Var.N(i3 + 4);
                    long c2 = ee9.c(td8Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            ee9Var.g = j4;
            ee9Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = ee9Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                qs4 qs4Var = new qs4(new hoh((byte) 14), new si4(lvdVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = qs4Var;
                this.j.E0(qs4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.E0(new if0(j8));
            }
        }
        qs4 qs4Var2 = this.i;
        if (qs4Var2 != null && qs4Var2.c != null) {
            return qs4Var2.a((og3) mf4Var, p41Var);
        }
        og3 og3Var3 = (og3) mf4Var;
        og3Var3.f = r2;
        long h = j3 != -1 ? j3 - og3Var3.h() : -1L;
        if (h != -1 && h < 4) {
            g();
            return -1;
        }
        td8 td8Var2 = this.c;
        if (!og3Var3.e(td8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        td8Var2.N(r2);
        int m = td8Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            og3Var3.e(td8Var2.a, r2, 10, r2);
            td8Var2.N(9);
            og3Var3.j((td8Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            og3Var3.e(td8Var2.a, r2, 2, r2);
            td8Var2.N(r2);
            og3Var3.j(td8Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            og3Var3.j(r3, r2);
            return r2;
        }
        int i5 = m & q28.d4;
        SparseArray sparseArray = this.b;
        fe9 fe9Var = (fe9) sparseArray.get(i5);
        if (!this.e) {
            if (fe9Var == null) {
                if (i5 == 189) {
                    y14Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = og3Var3.d;
                } else if ((m & q28.A3) == 192) {
                    y14Var = new gv7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = og3Var3.d;
                } else if ((m & q28.P3) == 224) {
                    y14Var = new zp5(null, "video/mp2p");
                    this.g = r3;
                    this.h = og3Var3.d;
                } else {
                    y14Var = null;
                }
                if (y14Var != null) {
                    y14Var.g(this.j, new j9e(i5, 256));
                    fe9Var = new fe9(y14Var, this.a);
                    sparseArray.put(i5, fe9Var);
                }
            }
            if (og3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.S();
            }
        }
        og3Var3.e(td8Var2.a, r2, 2, r2);
        td8Var2.N(r2);
        int H = td8Var2.H() + 6;
        if (fe9Var == null) {
            og3Var3.j(H, r2);
            return r2;
        }
        td8Var2.K(H);
        og3Var3.d(td8Var2.a, r2, H, r2);
        td8Var2.N(6);
        y14 y14Var2 = fe9Var.a;
        wg1 wg1Var = fe9Var.c;
        td8Var2.k(r2, 3, wg1Var.b);
        wg1Var.l(r2);
        wg1Var.n(8);
        fe9Var.d = wg1Var.e();
        fe9Var.e = wg1Var.e();
        wg1Var.n(6);
        td8Var2.k(r2, wg1Var.f(8), wg1Var.b);
        wg1Var.l(r2);
        lvd lvdVar2 = fe9Var.b;
        if (fe9Var.d) {
            wg1Var.n(4);
            wg1Var.n(r3);
            wg1Var.n(r3);
            long f = (wg1Var.f(3) << 30) | (wg1Var.f(15) << 15) | wg1Var.f(15);
            wg1Var.n(r3);
            if (!fe9Var.f && fe9Var.e) {
                wg1Var.n(4);
                wg1Var.n(r3);
                wg1Var.n(r3);
                wg1Var.n(r3);
                lvdVar2.b((wg1Var.f(3) << 30) | (wg1Var.f(15) << 15) | wg1Var.f(15));
                fe9Var.f = r3;
            }
            j2 = lvdVar2.b(f);
        } else {
            j2 = j;
        }
        y14Var2.f(4, j2);
        y14Var2.a(td8Var2);
        y14Var2.d();
        td8Var2.M(td8Var2.a.length);
        return r2;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        byte[] bArr = new byte[14];
        og3 og3Var = (og3) mf4Var;
        og3Var.e(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            og3Var.a(bArr[13] & 7, false);
            og3Var.e(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        lvd lvdVar = this.a;
        boolean z = lvdVar.e() == -9223372036854775807L;
        if (!z) {
            long d = lvdVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            lvdVar.g(j2);
        }
        qs4 qs4Var = this.i;
        if (qs4Var != null) {
            qs4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            fe9 fe9Var = (fe9) sparseArray.valueAt(i);
            fe9Var.f = false;
            fe9Var.a.c();
            i++;
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.j = nf4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((fe9) sparseArray.valueAt(i)).a.e();
            i++;
        }
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
