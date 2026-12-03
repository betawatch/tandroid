// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ew7 implements ea4 {
    public ga4 a;
    public qib b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            bd3 bd3Var = (bd3) fa4Var;
            if (!g(bd3Var)) {
                throw f38.a("Failed to determine bitstream type", null);
            }
            bd3Var.f = 0;
        }
        if (!this.c) {
            u7c e0 = this.a.e0(0, 1);
            this.a.B();
            qib qibVar = this.b;
            qibVar.c = this.a;
            qibVar.b = e0;
            qibVar.d(true);
            this.c = true;
        }
        qib qibVar2 = this.b;
        gw7 gw7Var = qibVar2.a;
        c38 c38Var = gw7Var.b;
        qibVar2.b.getClass();
        String str = gic.a;
        byte b2 = qibVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((bd3) fa4Var).l((int) qibVar2.f, false);
                qibVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                jnb.c();
                return 0;
            }
            bd3 bd3Var2 = (bd3) fa4Var;
            long o = qibVar2.d.o(bd3Var2);
            if (o >= 0) {
                t21Var.a = o;
                return 1;
            }
            if (o < -1) {
                qibVar2.a(-(o + 2));
            }
            if (!qibVar2.l) {
                j4a D = qibVar2.d.D();
                D.getClass();
                qibVar2.c.m0(D);
                qibVar2.b.d(D.h());
                qibVar2.l = true;
            }
            if (qibVar2.k <= 0 && !gw7Var.b(bd3Var2)) {
                qibVar2.h = (byte) 3;
                return -1;
            }
            qibVar2.k = 0L;
            long b3 = qibVar2.b(c38Var);
            if (b3 >= 0) {
                long j = qibVar2.g;
                if (j + b3 >= qibVar2.e) {
                    qibVar2.b.e(c38Var.c, c38Var);
                    qibVar2.b.a((j * 1000000) / qibVar2.i, 1, c38Var.c, 0, null);
                    qibVar2.e = -1L;
                }
            }
            qibVar2.g += b3;
            return 0;
        }
        while (true) {
            bd3 bd3Var3 = (bd3) fa4Var;
            if (!gw7Var.b(bd3Var3)) {
                qibVar2.h = (byte) 3;
                return -1;
            }
            long j2 = bd3Var3.d;
            long j3 = qibVar2.f;
            qibVar2.k = j2 - j3;
            if (qibVar2.c(c38Var, j3, qibVar2.j)) {
                qibVar2.f = ((bd3) fa4Var).d;
            } else {
                cr4 cr4Var = (cr4) qibVar2.j.b;
                qibVar2.i = cr4Var.P;
                if (!qibVar2.m) {
                    qibVar2.b.g(cr4Var);
                    qibVar2.m = true;
                }
                rz0 rz0Var = (rz0) qibVar2.j.c;
                if (rz0Var != null) {
                    qibVar2.d = rz0Var;
                } else {
                    long j4 = ((bd3) fa4Var).c;
                    if (j4 != -1) {
                        hw7 hw7Var = gw7Var.a;
                        boolean z = (hw7Var.a & 4) != 0;
                        long j5 = qibVar2.f;
                        long j6 = hw7Var.d + hw7Var.e;
                        long j7 = hw7Var.b;
                        b = 2;
                        qibVar2.d = new ke3(qibVar2, j5, j4, j6, j7, z);
                        qibVar2.h = b;
                        bArr = c38Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        c38Var.L(c38Var.c, Arrays.copyOf(bArr, Math.max(65025, c38Var.c)));
                        return 0;
                    }
                    qibVar2.d = new wgf((byte) 26);
                }
                b = 2;
                qibVar2.h = b;
                bArr = c38Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        try {
            return g((bd3) fa4Var);
        } catch (f38 unused) {
            return false;
        }
    }

    @Override // ea4
    public final void d(long j, long j2) {
        qib qibVar = this.b;
        if (qibVar != null) {
            gw7 gw7Var = qibVar.a;
            hw7 hw7Var = gw7Var.a;
            hw7Var.a = (short) 0;
            hw7Var.b = 0L;
            hw7Var.c = (short) 0;
            hw7Var.d = 0;
            hw7Var.e = 0;
            gw7Var.b.K(0);
            gw7Var.c = -1;
            gw7Var.e = false;
            if (j == 0) {
                qibVar.d(!qibVar.l);
                return;
            }
            if (qibVar.h != 0) {
                long j3 = (qibVar.i * j2) / 1000000;
                qibVar.e = j3;
                iw7 iw7Var = qibVar.d;
                String str = gic.a;
                iw7Var.p0(j3);
                qibVar.h = (byte) 2;
            }
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.a = ga4Var;
    }

    public final boolean g(bd3 bd3Var) {
        boolean z;
        hw7 hw7Var = new hw7();
        if (hw7Var.a(bd3Var, true) && (hw7Var.a & 2) == 2) {
            int min = Math.min(hw7Var.e, 8);
            c38 c38Var = new c38(min);
            bd3Var.d(c38Var.a, 0, min, false);
            c38Var.N(0);
            if (c38Var.a() >= 5 && c38Var.A() == 127 && c38Var.C() == 1179402563) {
                this.b = new xm4();
                return true;
            }
            c38Var.N(0);
            try {
                z = o9f.c(1, c38Var, true);
            } catch (f38 unused) {
                z = false;
            }
            if (z) {
                this.b = new nuc();
            } else {
                c38Var.N(0);
                if (zy7.e(c38Var, zy7.o)) {
                    this.b = new zy7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
