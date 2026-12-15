// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mz7 implements za4 {
    public bb4 a;
    public pmb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            yd3 yd3Var = (yd3) ab4Var;
            if (!g(yd3Var)) {
                throw s68.a("Failed to determine bitstream type", null);
            }
            yd3Var.f = 0;
        }
        if (!this.c) {
            wbc m0 = this.a.m0(0, 1);
            this.a.C();
            pmb pmbVar = this.b;
            pmbVar.c = this.a;
            pmbVar.b = m0;
            pmbVar.d(true);
            this.c = true;
        }
        pmb pmbVar2 = this.b;
        oz7 oz7Var = pmbVar2.a;
        p68 p68Var = oz7Var.b;
        pmbVar2.b.getClass();
        String str = gmc.a;
        byte b2 = pmbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((yd3) ab4Var).l((int) pmbVar2.f, false);
                pmbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                irb.a();
                return 0;
            }
            yd3 yd3Var2 = (yd3) ab4Var;
            long g = pmbVar2.d.g(yd3Var2);
            if (g >= 0) {
                e31Var.a = g;
                return 1;
            }
            if (g < -1) {
                pmbVar2.a(-(g + 2));
            }
            if (!pmbVar2.l) {
                u7a j = pmbVar2.d.j();
                j.getClass();
                pmbVar2.c.w0(j);
                pmbVar2.b.d(j.h());
                pmbVar2.l = true;
            }
            if (pmbVar2.k <= 0 && !oz7Var.b(yd3Var2)) {
                pmbVar2.h = (byte) 3;
                return -1;
            }
            pmbVar2.k = 0L;
            long b3 = pmbVar2.b(p68Var);
            if (b3 >= 0) {
                long j2 = pmbVar2.g;
                if (j2 + b3 >= pmbVar2.e) {
                    pmbVar2.b.e(p68Var.c, p68Var);
                    pmbVar2.b.a((j2 * 1000000) / pmbVar2.i, 1, p68Var.c, 0, null);
                    pmbVar2.e = -1L;
                }
            }
            pmbVar2.g += b3;
            return 0;
        }
        while (true) {
            yd3 yd3Var3 = (yd3) ab4Var;
            if (!oz7Var.b(yd3Var3)) {
                pmbVar2.h = (byte) 3;
                return -1;
            }
            long j3 = yd3Var3.d;
            long j4 = pmbVar2.f;
            pmbVar2.k = j3 - j4;
            if (pmbVar2.c(p68Var, j4, pmbVar2.j)) {
                pmbVar2.f = ((yd3) ab4Var).d;
            } else {
                fs4 fs4Var = (fs4) pmbVar2.j.b;
                pmbVar2.i = fs4Var.P;
                if (!pmbVar2.m) {
                    pmbVar2.b.g(fs4Var);
                    pmbVar2.m = true;
                }
                c01 c01Var = (c01) pmbVar2.j.c;
                if (c01Var != null) {
                    pmbVar2.d = c01Var;
                } else {
                    long j5 = ((yd3) ab4Var).c;
                    if (j5 != -1) {
                        pz7 pz7Var = oz7Var.a;
                        boolean z = (pz7Var.a & 4) != 0;
                        long j6 = pmbVar2.f;
                        long j7 = pz7Var.d + pz7Var.e;
                        long j8 = pz7Var.b;
                        b = 2;
                        pmbVar2.d = new hf3(pmbVar2, j6, j5, j7, j8, z);
                        pmbVar2.h = b;
                        bArr = p68Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        p68Var.L(p68Var.c, Arrays.copyOf(bArr, Math.max(65025, p68Var.c)));
                        return 0;
                    }
                    pmbVar2.d = new ukf((byte) 26);
                }
                b = 2;
                pmbVar2.h = b;
                bArr = p68Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        try {
            return g((yd3) ab4Var);
        } catch (s68 unused) {
            return false;
        }
    }

    @Override // za4
    public final void d(long j, long j2) {
        pmb pmbVar = this.b;
        if (pmbVar != null) {
            oz7 oz7Var = pmbVar.a;
            pz7 pz7Var = oz7Var.a;
            pz7Var.a = (short) 0;
            pz7Var.b = 0L;
            pz7Var.c = (short) 0;
            pz7Var.d = 0;
            pz7Var.e = 0;
            oz7Var.b.K(0);
            oz7Var.c = -1;
            oz7Var.e = false;
            if (j == 0) {
                pmbVar.d(!pmbVar.l);
                return;
            }
            if (pmbVar.h != 0) {
                long j3 = (pmbVar.i * j2) / 1000000;
                pmbVar.e = j3;
                qz7 qz7Var = pmbVar.d;
                String str = gmc.a;
                qz7Var.T(j3);
                pmbVar.h = (byte) 2;
            }
        }
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        pz7 pz7Var = new pz7();
        if (pz7Var.a(yd3Var, true) && (pz7Var.a & 2) == 2) {
            int min = Math.min(pz7Var.e, 8);
            p68 p68Var = new p68(min);
            yd3Var.f(p68Var.a, 0, min, false);
            p68Var.N(0);
            if (p68Var.a() >= 5 && p68Var.A() == 127 && p68Var.C() == 1179402563) {
                this.b = new ao4();
                return true;
            }
            p68Var.N(0);
            try {
                z = tdf.c(1, p68Var, true);
            } catch (s68 unused) {
                z = false;
            }
            if (z) {
                this.b = new oyc();
            } else {
                p68Var.N(0);
                if (l28.e(p68Var, l28.o)) {
                    this.b = new l28();
                }
            }
            return true;
        }
        return false;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
