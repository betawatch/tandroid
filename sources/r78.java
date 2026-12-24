// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r78 implements tf4 {
    public vf4 a;
    public uwb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            xg3 xg3Var = (xg3) uf4Var;
            if (!g(xg3Var)) {
                throw bf8.a("Failed to determine bitstream type", null);
            }
            xg3Var.f = 0;
        }
        if (!this.c) {
            vmc n1 = this.a.n1(0, 1);
            this.a.a0();
            uwb uwbVar = this.b;
            uwbVar.c = this.a;
            uwbVar.b = n1;
            uwbVar.d(true);
            this.c = true;
        }
        uwb uwbVar2 = this.b;
        t78 t78Var = uwbVar2.a;
        ye8 ye8Var = t78Var.b;
        uwbVar2.b.getClass();
        String str = ayc.a;
        byte b2 = uwbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((xg3) uf4Var).i((int) uwbVar2.f, false);
                uwbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                w5c.e();
                return 0;
            }
            xg3 xg3Var2 = (xg3) uf4Var;
            long u = uwbVar2.d.u(xg3Var2);
            if (u >= 0) {
                w41Var.a = u;
                return 1;
            }
            if (u < -1) {
                uwbVar2.a(-(u + 2));
            }
            if (!uwbVar2.l) {
                iha f0 = uwbVar2.d.f0();
                f0.getClass();
                uwbVar2.c.A1(f0);
                uwbVar2.b.d(f0.h());
                uwbVar2.l = true;
            }
            if (uwbVar2.k <= 0 && !t78Var.b(xg3Var2)) {
                uwbVar2.h = (byte) 3;
                return -1;
            }
            uwbVar2.k = 0L;
            long b3 = uwbVar2.b(ye8Var);
            if (b3 >= 0) {
                long j = uwbVar2.g;
                if (j + b3 >= uwbVar2.e) {
                    uwbVar2.b.e(ye8Var.c, ye8Var);
                    uwbVar2.b.a((j * 1000000) / uwbVar2.i, 1, ye8Var.c, 0, null);
                    uwbVar2.e = -1L;
                }
            }
            uwbVar2.g += b3;
            return 0;
        }
        while (true) {
            xg3 xg3Var3 = (xg3) uf4Var;
            if (!t78Var.b(xg3Var3)) {
                uwbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = xg3Var3.d;
            long j3 = uwbVar2.f;
            uwbVar2.k = j2 - j3;
            if (uwbVar2.c(ye8Var, j3, uwbVar2.j)) {
                uwbVar2.f = ((xg3) uf4Var).d;
            } else {
                ix4 ix4Var = (ix4) uwbVar2.j.b;
                uwbVar2.i = ix4Var.P;
                if (!uwbVar2.m) {
                    uwbVar2.b.g(ix4Var);
                    uwbVar2.m = true;
                }
                q11 q11Var = (q11) uwbVar2.j.c;
                if (q11Var != null) {
                    uwbVar2.d = q11Var;
                } else {
                    long j4 = ((xg3) uf4Var).c;
                    if (j4 != -1) {
                        u78 u78Var = t78Var.a;
                        boolean z = (u78Var.a & 4) != 0;
                        long j5 = uwbVar2.f;
                        long j6 = u78Var.d + u78Var.e;
                        long j7 = u78Var.b;
                        b = 2;
                        uwbVar2.d = new hi3(uwbVar2, j5, j4, j6, j7, z);
                        uwbVar2.h = b;
                        bArr = ye8Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        ye8Var.L(ye8Var.c, Arrays.copyOf(bArr, Math.max(65025, ye8Var.c)));
                        return 0;
                    }
                    uwbVar2.d = new wuf((byte) 27);
                }
                b = 2;
                uwbVar2.h = b;
                bArr = ye8Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        try {
            return g((xg3) uf4Var);
        } catch (bf8 unused) {
            return false;
        }
    }

    @Override // tf4
    public final void d(long j, long j2) {
        uwb uwbVar = this.b;
        if (uwbVar != null) {
            t78 t78Var = uwbVar.a;
            u78 u78Var = t78Var.a;
            u78Var.a = (short) 0;
            u78Var.b = 0L;
            u78Var.c = (short) 0;
            u78Var.d = 0;
            u78Var.e = 0;
            t78Var.b.K(0);
            t78Var.c = -1;
            t78Var.e = false;
            if (j == 0) {
                uwbVar.d(!uwbVar.l);
                return;
            }
            if (uwbVar.h != 0) {
                long j3 = (uwbVar.i * j2) / 1000000;
                uwbVar.e = j3;
                v78 v78Var = uwbVar.d;
                String str = ayc.a;
                v78Var.a1(j3);
                uwbVar.h = (byte) 2;
            }
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.a = vf4Var;
    }

    public final boolean g(xg3 xg3Var) {
        boolean z;
        u78 u78Var = new u78();
        if (u78Var.a(xg3Var, true) && (u78Var.a & 2) == 2) {
            int min = Math.min(u78Var.e, 8);
            ye8 ye8Var = new ye8(min);
            xg3Var.h(ye8Var.a, 0, min, false);
            ye8Var.N(0);
            if (ye8Var.a() >= 5 && ye8Var.A() == 127 && ye8Var.C() == 1179402563) {
                this.b = new bt4();
                return true;
            }
            ye8Var.N(0);
            try {
                z = prf.c(1, ye8Var, true);
            } catch (bf8 unused) {
                z = false;
            }
            if (z) {
                this.b = new wbd();
            } else {
                ye8Var.N(0);
                if (sa8.e(ye8Var, sa8.o)) {
                    this.b = new sa8();
                }
            }
            return true;
        }
        return false;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
