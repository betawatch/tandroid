// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fw7 implements fa4 {
    public ha4 a;
    public rib b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            cd3 cd3Var = (cd3) ga4Var;
            if (!g(cd3Var)) {
                throw g38.a("Failed to determine bitstream type", null);
            }
            cd3Var.f = 0;
        }
        if (!this.c) {
            v7c e0 = this.a.e0(0, 1);
            this.a.B();
            rib ribVar = this.b;
            ribVar.c = this.a;
            ribVar.b = e0;
            ribVar.d(true);
            this.c = true;
        }
        rib ribVar2 = this.b;
        hw7 hw7Var = ribVar2.a;
        d38 d38Var = hw7Var.b;
        ribVar2.b.getClass();
        String str = hic.a;
        byte b2 = ribVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((cd3) ga4Var).l((int) ribVar2.f, false);
                ribVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                knb.c();
                return 0;
            }
            cd3 cd3Var2 = (cd3) ga4Var;
            long o = ribVar2.d.o(cd3Var2);
            if (o >= 0) {
                u21Var.a = o;
                return 1;
            }
            if (o < -1) {
                ribVar2.a(-(o + 2));
            }
            if (!ribVar2.l) {
                k4a D = ribVar2.d.D();
                D.getClass();
                ribVar2.c.m0(D);
                ribVar2.b.d(D.h());
                ribVar2.l = true;
            }
            if (ribVar2.k <= 0 && !hw7Var.b(cd3Var2)) {
                ribVar2.h = (byte) 3;
                return -1;
            }
            ribVar2.k = 0L;
            long b3 = ribVar2.b(d38Var);
            if (b3 >= 0) {
                long j = ribVar2.g;
                if (j + b3 >= ribVar2.e) {
                    ribVar2.b.e(d38Var.c, d38Var);
                    ribVar2.b.a((j * 1000000) / ribVar2.i, 1, d38Var.c, 0, null);
                    ribVar2.e = -1L;
                }
            }
            ribVar2.g += b3;
            return 0;
        }
        while (true) {
            cd3 cd3Var3 = (cd3) ga4Var;
            if (!hw7Var.b(cd3Var3)) {
                ribVar2.h = (byte) 3;
                return -1;
            }
            long j2 = cd3Var3.d;
            long j3 = ribVar2.f;
            ribVar2.k = j2 - j3;
            if (ribVar2.c(d38Var, j3, ribVar2.j)) {
                ribVar2.f = ((cd3) ga4Var).d;
            } else {
                er4 er4Var = (er4) ribVar2.j.b;
                ribVar2.i = er4Var.P;
                if (!ribVar2.m) {
                    ribVar2.b.g(er4Var);
                    ribVar2.m = true;
                }
                sz0 sz0Var = (sz0) ribVar2.j.c;
                if (sz0Var != null) {
                    ribVar2.d = sz0Var;
                } else {
                    long j4 = ((cd3) ga4Var).c;
                    if (j4 != -1) {
                        iw7 iw7Var = hw7Var.a;
                        boolean z = (iw7Var.a & 4) != 0;
                        long j5 = ribVar2.f;
                        long j6 = iw7Var.d + iw7Var.e;
                        long j7 = iw7Var.b;
                        b = 2;
                        ribVar2.d = new le3(ribVar2, j5, j4, j6, j7, z);
                        ribVar2.h = b;
                        bArr = d38Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        d38Var.L(d38Var.c, Arrays.copyOf(bArr, Math.max(65025, d38Var.c)));
                        return 0;
                    }
                    ribVar2.d = new wgf((byte) 26);
                }
                b = 2;
                ribVar2.h = b;
                bArr = d38Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        try {
            return g((cd3) ga4Var);
        } catch (g38 unused) {
            return false;
        }
    }

    @Override // fa4
    public final void d(long j, long j2) {
        rib ribVar = this.b;
        if (ribVar != null) {
            hw7 hw7Var = ribVar.a;
            iw7 iw7Var = hw7Var.a;
            iw7Var.a = (short) 0;
            iw7Var.b = 0L;
            iw7Var.c = (short) 0;
            iw7Var.d = 0;
            iw7Var.e = 0;
            hw7Var.b.K(0);
            hw7Var.c = -1;
            hw7Var.e = false;
            if (j == 0) {
                ribVar.d(!ribVar.l);
                return;
            }
            if (ribVar.h != 0) {
                long j3 = (ribVar.i * j2) / 1000000;
                ribVar.e = j3;
                jw7 jw7Var = ribVar.d;
                String str = hic.a;
                jw7Var.p0(j3);
                ribVar.h = (byte) 2;
            }
        }
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.a = ha4Var;
    }

    public final boolean g(cd3 cd3Var) {
        boolean z;
        iw7 iw7Var = new iw7();
        if (iw7Var.a(cd3Var, true) && (iw7Var.a & 2) == 2) {
            int min = Math.min(iw7Var.e, 8);
            d38 d38Var = new d38(min);
            cd3Var.d(d38Var.a, 0, min, false);
            d38Var.N(0);
            if (d38Var.a() >= 5 && d38Var.A() == 127 && d38Var.C() == 1179402563) {
                this.b = new ym4();
                return true;
            }
            d38Var.N(0);
            try {
                z = o9f.c(1, d38Var, true);
            } catch (g38 unused) {
                z = false;
            }
            if (z) {
                this.b = new ouc();
            } else {
                d38Var.N(0);
                if (az7.e(d38Var, az7.o)) {
                    this.b = new az7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
