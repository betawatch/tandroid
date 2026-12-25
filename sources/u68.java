// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u68 implements rf4 {
    public tf4 a;
    public wvb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            vg3 vg3Var = (vg3) sf4Var;
            if (!g(vg3Var)) {
                throw be8.a("Failed to determine bitstream type", null);
            }
            vg3Var.f = 0;
        }
        if (!this.c) {
            llc m1 = this.a.m1(0, 1);
            this.a.Z();
            wvb wvbVar = this.b;
            wvbVar.c = this.a;
            wvbVar.b = m1;
            wvbVar.d(true);
            this.c = true;
        }
        wvb wvbVar2 = this.b;
        w68 w68Var = wvbVar2.a;
        yd8 yd8Var = w68Var.b;
        wvbVar2.b.getClass();
        String str = swc.a;
        byte b2 = wvbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((vg3) sf4Var).i((int) wvbVar2.f, false);
                wvbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                qac.e();
                return 0;
            }
            vg3 vg3Var2 = (vg3) sf4Var;
            long u = wvbVar2.d.u(vg3Var2);
            if (u >= 0) {
                u41Var.a = u;
                return 1;
            }
            if (u < -1) {
                wvbVar2.a(-(u + 2));
            }
            if (!wvbVar2.l) {
                iga e0 = wvbVar2.d.e0();
                e0.getClass();
                wvbVar2.c.z1(e0);
                wvbVar2.b.d(e0.h());
                wvbVar2.l = true;
            }
            if (wvbVar2.k <= 0 && !w68Var.b(vg3Var2)) {
                wvbVar2.h = (byte) 3;
                return -1;
            }
            wvbVar2.k = 0L;
            long b3 = wvbVar2.b(yd8Var);
            if (b3 >= 0) {
                long j = wvbVar2.g;
                if (j + b3 >= wvbVar2.e) {
                    wvbVar2.b.e(yd8Var.c, yd8Var);
                    wvbVar2.b.a((j * 1000000) / wvbVar2.i, 1, yd8Var.c, 0, null);
                    wvbVar2.e = -1L;
                }
            }
            wvbVar2.g += b3;
            return 0;
        }
        while (true) {
            vg3 vg3Var3 = (vg3) sf4Var;
            if (!w68Var.b(vg3Var3)) {
                wvbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = vg3Var3.d;
            long j3 = wvbVar2.f;
            wvbVar2.k = j2 - j3;
            if (wvbVar2.c(yd8Var, j3, wvbVar2.j)) {
                wvbVar2.f = ((vg3) sf4Var).d;
            } else {
                gx4 gx4Var = (gx4) wvbVar2.j.b;
                wvbVar2.i = gx4Var.P;
                if (!wvbVar2.m) {
                    wvbVar2.b.g(gx4Var);
                    wvbVar2.m = true;
                }
                p11 p11Var = (p11) wvbVar2.j.c;
                if (p11Var != null) {
                    wvbVar2.d = p11Var;
                } else {
                    long j4 = ((vg3) sf4Var).c;
                    if (j4 != -1) {
                        x68 x68Var = w68Var.a;
                        boolean z = (x68Var.a & 4) != 0;
                        long j5 = wvbVar2.f;
                        long j6 = x68Var.d + x68Var.e;
                        long j7 = x68Var.b;
                        b = 2;
                        wvbVar2.d = new fi3(wvbVar2, j5, j4, j6, j7, z);
                        wvbVar2.h = b;
                        bArr = yd8Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        yd8Var.L(yd8Var.c, Arrays.copyOf(bArr, Math.max(65025, yd8Var.c)));
                        return 0;
                    }
                    wvbVar2.d = new ntf((byte) 27);
                }
                b = 2;
                wvbVar2.h = b;
                bArr = yd8Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        try {
            return g((vg3) sf4Var);
        } catch (be8 unused) {
            return false;
        }
    }

    @Override // rf4
    public final void d(long j, long j2) {
        wvb wvbVar = this.b;
        if (wvbVar != null) {
            w68 w68Var = wvbVar.a;
            x68 x68Var = w68Var.a;
            x68Var.a = (short) 0;
            x68Var.b = 0L;
            x68Var.c = (short) 0;
            x68Var.d = 0;
            x68Var.e = 0;
            w68Var.b.K(0);
            w68Var.c = -1;
            w68Var.e = false;
            if (j == 0) {
                wvbVar.d(!wvbVar.l);
                return;
            }
            if (wvbVar.h != 0) {
                long j3 = (wvbVar.i * j2) / 1000000;
                wvbVar.e = j3;
                y68 y68Var = wvbVar.d;
                String str = swc.a;
                y68Var.Z0(j3);
                wvbVar.h = (byte) 2;
            }
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.a = tf4Var;
    }

    public final boolean g(vg3 vg3Var) {
        boolean z;
        x68 x68Var = new x68();
        if (x68Var.a(vg3Var, true) && (x68Var.a & 2) == 2) {
            int min = Math.min(x68Var.e, 8);
            yd8 yd8Var = new yd8(min);
            vg3Var.h(yd8Var.a, 0, min, false);
            yd8Var.N(0);
            if (yd8Var.a() >= 5 && yd8Var.A() == 127 && yd8Var.C() == 1179402563) {
                this.b = new zs4();
                return true;
            }
            yd8Var.N(0);
            try {
                z = iqf.c(1, yd8Var, true);
            } catch (be8 unused) {
                z = false;
            }
            if (z) {
                this.b = new mad();
            } else {
                yd8Var.N(0);
                if (v98.e(yd8Var, v98.o)) {
                    this.b = new v98();
                }
            }
            return true;
        }
        return false;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
