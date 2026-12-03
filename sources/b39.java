// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b39 implements ea4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public vm4 i;
    public ga4 j;
    public boolean k;
    public final ryb a = new ryb(0);
    public final c38 c = new c38(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final z29 d = new z29((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // ea4
    public final int b(fa4 fa4Var, t21 t21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        dx3 dx3Var;
        z29 z29Var = this.d;
        ryb rybVar = z29Var.b;
        this.j.getClass();
        long j3 = ((bd3) fa4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !z29Var.d) {
            c38 c38Var = z29Var.c;
            if (!z29Var.f) {
                bd3 bd3Var = (bd3) fa4Var;
                long j5 = bd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (bd3Var.d != j6) {
                    t21Var.a = j6;
                    return 1;
                }
                c38Var.K(min);
                bd3Var.f = 0;
                bd3Var.d(c38Var.a, 0, min, false);
                int i = c38Var.b;
                int i2 = c38Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (z29.b(i2, c38Var.a) == 442) {
                        c38Var.N(i2 + 4);
                        long c = z29.c(c38Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                z29Var.h = j4;
                z29Var.f = true;
                return 0;
            }
            if (z29Var.h == -9223372036854775807L) {
                z29Var.a((bd3) fa4Var);
                return 0;
            }
            if (z29Var.e) {
                long j7 = z29Var.g;
                if (j7 == -9223372036854775807L) {
                    z29Var.a((bd3) fa4Var);
                    return 0;
                }
                z29Var.i = rybVar.c(z29Var.h) - rybVar.b(j7);
                z29Var.a((bd3) fa4Var);
                return 0;
            }
            bd3 bd3Var2 = (bd3) fa4Var;
            int min2 = (int) Math.min(20000L, bd3Var2.c);
            if (bd3Var2.d != 0) {
                t21Var.a = 0L;
                return 1;
            }
            c38Var.K(min2);
            bd3Var2.f = 0;
            bd3Var2.d(c38Var.a, 0, min2, false);
            int i3 = c38Var.b;
            int i4 = c38Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (z29.b(i3, c38Var.a) == 442) {
                    c38Var.N(i3 + 4);
                    long c2 = z29.c(c38Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            z29Var.g = j4;
            z29Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = z29Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                vm4 vm4Var = new vm4(new khe(), new dm4(rybVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = vm4Var;
                this.j.m0(vm4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new nd0(j8));
            }
        }
        vm4 vm4Var2 = this.i;
        if (vm4Var2 != null && vm4Var2.c != null) {
            return vm4Var2.a((bd3) fa4Var, t21Var);
        }
        bd3 bd3Var3 = (bd3) fa4Var;
        bd3Var3.f = r2;
        long e = j3 != -1 ? j3 - bd3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        c38 c38Var2 = this.c;
        if (!bd3Var3.d(c38Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        c38Var2.N(r2);
        int m = c38Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            bd3Var3.d(c38Var2.a, r2, 10, r2);
            c38Var2.N(9);
            bd3Var3.l((c38Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            bd3Var3.d(c38Var2.a, r2, 2, r2);
            c38Var2.N(r2);
            bd3Var3.l(c38Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            bd3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & ds7.d4;
        SparseArray sparseArray = this.b;
        a39 a39Var = (a39) sparseArray.get(i5);
        if (!this.e) {
            if (a39Var == null) {
                if (i5 == 189) {
                    dx3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = bd3Var3.d;
                } else if ((m & ds7.A3) == 192) {
                    dx3Var = new dm7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = bd3Var3.d;
                } else if ((m & ds7.O3) == 224) {
                    dx3Var = new sh5(null, "video/mp2p");
                    this.g = r3;
                    this.h = bd3Var3.d;
                } else {
                    dx3Var = null;
                }
                if (dx3Var != null) {
                    dx3Var.h(this.j, new icc(i5, 256));
                    a39Var = new a39(dx3Var, this.a);
                    sparseArray.put(i5, a39Var);
                }
            }
            if (bd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.B();
            }
        }
        bd3Var3.d(c38Var2.a, r2, 2, r2);
        c38Var2.N(r2);
        int H = c38Var2.H() + 6;
        if (a39Var == null) {
            bd3Var3.l(H, r2);
            return r2;
        }
        c38Var2.K(H);
        bd3Var3.c(c38Var2.a, r2, H, r2);
        c38Var2.N(6);
        dx3 dx3Var2 = a39Var.a;
        ze1 ze1Var = a39Var.c;
        c38Var2.k(r2, 3, ze1Var.b);
        ze1Var.l(r2);
        ze1Var.n(8);
        a39Var.d = ze1Var.e();
        a39Var.e = ze1Var.e();
        ze1Var.n(6);
        c38Var2.k(r2, ze1Var.f(8), ze1Var.b);
        ze1Var.l(r2);
        ryb rybVar2 = a39Var.b;
        if (a39Var.d) {
            ze1Var.n(4);
            ze1Var.n(r3);
            ze1Var.n(r3);
            long f = (ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15);
            ze1Var.n(r3);
            if (!a39Var.f && a39Var.e) {
                ze1Var.n(4);
                ze1Var.n(r3);
                ze1Var.n(r3);
                ze1Var.n(r3);
                rybVar2.b((ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15));
                a39Var.f = r3;
            }
            j2 = rybVar2.b(f);
        } else {
            j2 = j;
        }
        dx3Var2.g(4, j2);
        dx3Var2.b(c38Var2);
        dx3Var2.e();
        c38Var2.M(c38Var2.a.length);
        return r2;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        byte[] bArr = new byte[14];
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            bd3Var.a(bArr[13] & 7, false);
            bd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // ea4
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
        vm4 vm4Var = this.i;
        if (vm4Var != null) {
            vm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            a39 a39Var = (a39) sparseArray.valueAt(i);
            a39Var.f = false;
            a39Var.a.d();
            i++;
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.j = ga4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((a39) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
