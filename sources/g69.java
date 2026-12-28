// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g69 implements wb4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public vo4 i;
    public yb4 j;
    public boolean k;
    public final aoe a = new aoe(0);
    public final z68 c = new z68(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final e69 d = new e69((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // wb4
    public final int b(xb4 xb4Var, o31 o31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        yy3 yy3Var;
        e69 e69Var = this.d;
        aoe aoeVar = e69Var.b;
        this.j.getClass();
        long j3 = ((sd3) xb4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !e69Var.d) {
            z68 z68Var = e69Var.c;
            if (!e69Var.f) {
                sd3 sd3Var = (sd3) xb4Var;
                long j5 = sd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (sd3Var.d != j6) {
                    o31Var.a = j6;
                    return 1;
                }
                z68Var.K(min);
                sd3Var.f = 0;
                sd3Var.i(z68Var.a, 0, min, false);
                int i = z68Var.b;
                int i2 = z68Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (e69.b(i2, z68Var.a) == 442) {
                        z68Var.N(i2 + 4);
                        long c = e69.c(z68Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                e69Var.h = j4;
                e69Var.f = true;
                return 0;
            }
            if (e69Var.h == -9223372036854775807L) {
                e69Var.a((sd3) xb4Var);
                return 0;
            }
            if (e69Var.e) {
                long j7 = e69Var.g;
                if (j7 == -9223372036854775807L) {
                    e69Var.a((sd3) xb4Var);
                    return 0;
                }
                e69Var.i = aoeVar.c(e69Var.h) - aoeVar.b(j7);
                e69Var.a((sd3) xb4Var);
                return 0;
            }
            sd3 sd3Var2 = (sd3) xb4Var;
            int min2 = (int) Math.min(20000L, sd3Var2.c);
            if (sd3Var2.d != 0) {
                o31Var.a = 0L;
                return 1;
            }
            z68Var.K(min2);
            sd3Var2.f = 0;
            sd3Var2.i(z68Var.a, 0, min2, false);
            int i3 = z68Var.b;
            int i4 = z68Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (e69.b(i3, z68Var.a) == 442) {
                    z68Var.N(i3 + 4);
                    long c2 = e69.c(z68Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            e69Var.g = j4;
            e69Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = e69Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                vo4 vo4Var = new vo4(new egi((byte) 14), new jf4(aoeVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = vo4Var;
                this.j.Z0(vo4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.Z0(new pe0(j8));
            }
        }
        vo4 vo4Var2 = this.i;
        if (vo4Var2 != null && vo4Var2.c != null) {
            return vo4Var2.a((sd3) xb4Var, o31Var);
        }
        sd3 sd3Var3 = (sd3) xb4Var;
        sd3Var3.f = r2;
        long l = j3 != -1 ? j3 - sd3Var3.l() : -1L;
        if (l != -1 && l < 4) {
            g();
            return -1;
        }
        z68 z68Var2 = this.c;
        if (!sd3Var3.i(z68Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        z68Var2.N(r2);
        int m = z68Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            sd3Var3.i(z68Var2.a, r2, 10, r2);
            z68Var2.N(9);
            sd3Var3.h((z68Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            sd3Var3.i(z68Var2.a, r2, 2, r2);
            z68Var2.N(r2);
            sd3Var3.h(z68Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            sd3Var3.h(r3, r2);
            return r2;
        }
        int i5 = m & yv7.d4;
        SparseArray sparseArray = this.b;
        f69 f69Var = (f69) sparseArray.get(i5);
        if (!this.e) {
            if (f69Var == null) {
                if (i5 == 189) {
                    yy3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = sd3Var3.d;
                } else if ((m & yv7.A3) == 192) {
                    yy3Var = new qo7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = sd3Var3.d;
                } else if ((m & yv7.P3) == 224) {
                    yy3Var = new nk5(null, "video/mp2p");
                    this.g = r3;
                    this.h = sd3Var3.d;
                } else {
                    yy3Var = null;
                }
                if (yy3Var != null) {
                    yy3Var.k(this.j, new o1f(i5, 256));
                    f69Var = new f69(yy3Var, this.a);
                    sparseArray.put(i5, f69Var);
                }
            }
            if (sd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.n0();
            }
        }
        sd3Var3.i(z68Var2.a, r2, 2, r2);
        z68Var2.N(r2);
        int H = z68Var2.H() + 6;
        if (f69Var == null) {
            sd3Var3.h(H, r2);
            return r2;
        }
        z68Var2.K(H);
        sd3Var3.g(z68Var2.a, r2, H, r2);
        z68Var2.N(6);
        yy3 yy3Var2 = f69Var.a;
        of1 of1Var = f69Var.c;
        z68Var2.k(r2, 3, of1Var.b);
        of1Var.l(r2);
        of1Var.n(8);
        f69Var.d = of1Var.e();
        f69Var.e = of1Var.e();
        of1Var.n(6);
        z68Var2.k(r2, of1Var.f(8), of1Var.b);
        of1Var.l(r2);
        aoe aoeVar2 = f69Var.b;
        if (f69Var.d) {
            of1Var.n(4);
            of1Var.n(r3);
            of1Var.n(r3);
            long f = (of1Var.f(3) << 30) | (of1Var.f(15) << 15) | of1Var.f(15);
            of1Var.n(r3);
            if (!f69Var.f && f69Var.e) {
                of1Var.n(4);
                of1Var.n(r3);
                of1Var.n(r3);
                of1Var.n(r3);
                aoeVar2.b((of1Var.f(3) << 30) | (of1Var.f(15) << 15) | of1Var.f(15));
                f69Var.f = r3;
            }
            j2 = aoeVar2.b(f);
        } else {
            j2 = j;
        }
        yy3Var2.j(4, j2);
        yy3Var2.e(z68Var2);
        yy3Var2.h();
        z68Var2.M(z68Var2.a.length);
        return r2;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        byte[] bArr = new byte[14];
        sd3 sd3Var = (sd3) xb4Var;
        sd3Var.i(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            sd3Var.a(bArr[13] & 7, false);
            sd3Var.i(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        aoe aoeVar = this.a;
        boolean z = aoeVar.e() == -9223372036854775807L;
        if (!z) {
            long d = aoeVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            aoeVar.g(j2);
        }
        vo4 vo4Var = this.i;
        if (vo4Var != null) {
            vo4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            f69 f69Var = (f69) sparseArray.valueAt(i);
            f69Var.f = false;
            f69Var.a.g();
            i++;
        }
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.j = yb4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((f69) sparseArray.valueAt(i)).a.i();
            i++;
        }
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
