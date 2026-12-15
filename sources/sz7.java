// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sz7 implements cb4 {
    public eb4 a;
    public bnb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            yd3 yd3Var = (yd3) db4Var;
            if (!g(yd3Var)) {
                throw y68.a("Failed to determine bitstream type", null);
            }
            yd3Var.f = 0;
        }
        if (!this.c) {
            hcc m0 = this.a.m0(0, 1);
            this.a.C();
            bnb bnbVar = this.b;
            bnbVar.c = this.a;
            bnbVar.b = m0;
            bnbVar.d(true);
            this.c = true;
        }
        bnb bnbVar2 = this.b;
        uz7 uz7Var = bnbVar2.a;
        v68 v68Var = uz7Var.b;
        bnbVar2.b.getClass();
        String str = smc.a;
        byte b2 = bnbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((yd3) db4Var).l((int) bnbVar2.f, false);
                bnbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                vrb.a();
                return 0;
            }
            yd3 yd3Var2 = (yd3) db4Var;
            long g = bnbVar2.d.g(yd3Var2);
            if (g >= 0) {
                e31Var.a = g;
                return 1;
            }
            if (g < -1) {
                bnbVar2.a(-(g + 2));
            }
            if (!bnbVar2.l) {
                a8a j = bnbVar2.d.j();
                j.getClass();
                bnbVar2.c.w0(j);
                bnbVar2.b.d(j.h());
                bnbVar2.l = true;
            }
            if (bnbVar2.k <= 0 && !uz7Var.b(yd3Var2)) {
                bnbVar2.h = (byte) 3;
                return -1;
            }
            bnbVar2.k = 0L;
            long b3 = bnbVar2.b(v68Var);
            if (b3 >= 0) {
                long j2 = bnbVar2.g;
                if (j2 + b3 >= bnbVar2.e) {
                    bnbVar2.b.e(v68Var.c, v68Var);
                    bnbVar2.b.a((j2 * 1000000) / bnbVar2.i, 1, v68Var.c, 0, null);
                    bnbVar2.e = -1L;
                }
            }
            bnbVar2.g += b3;
            return 0;
        }
        while (true) {
            yd3 yd3Var3 = (yd3) db4Var;
            if (!uz7Var.b(yd3Var3)) {
                bnbVar2.h = (byte) 3;
                return -1;
            }
            long j3 = yd3Var3.d;
            long j4 = bnbVar2.f;
            bnbVar2.k = j3 - j4;
            if (bnbVar2.c(v68Var, j4, bnbVar2.j)) {
                bnbVar2.f = ((yd3) db4Var).d;
            } else {
                is4 is4Var = (is4) bnbVar2.j.b;
                bnbVar2.i = is4Var.P;
                if (!bnbVar2.m) {
                    bnbVar2.b.g(is4Var);
                    bnbVar2.m = true;
                }
                c01 c01Var = (c01) bnbVar2.j.c;
                if (c01Var != null) {
                    bnbVar2.d = c01Var;
                } else {
                    long j5 = ((yd3) db4Var).c;
                    if (j5 != -1) {
                        vz7 vz7Var = uz7Var.a;
                        boolean z = (vz7Var.a & 4) != 0;
                        long j6 = bnbVar2.f;
                        long j7 = vz7Var.d + vz7Var.e;
                        long j8 = vz7Var.b;
                        b = 2;
                        bnbVar2.d = new hf3(bnbVar2, j6, j5, j7, j8, z);
                        bnbVar2.h = b;
                        bArr = v68Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        v68Var.L(v68Var.c, Arrays.copyOf(bArr, Math.max(65025, v68Var.c)));
                        return 0;
                    }
                    bnbVar2.d = new ilf((byte) 26);
                }
                b = 2;
                bnbVar2.h = b;
                bArr = v68Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        try {
            return g((yd3) db4Var);
        } catch (y68 unused) {
            return false;
        }
    }

    @Override // cb4
    public final void d(long j, long j2) {
        bnb bnbVar = this.b;
        if (bnbVar != null) {
            uz7 uz7Var = bnbVar.a;
            vz7 vz7Var = uz7Var.a;
            vz7Var.a = (short) 0;
            vz7Var.b = 0L;
            vz7Var.c = (short) 0;
            vz7Var.d = 0;
            vz7Var.e = 0;
            uz7Var.b.K(0);
            uz7Var.c = -1;
            uz7Var.e = false;
            if (j == 0) {
                bnbVar.d(!bnbVar.l);
                return;
            }
            if (bnbVar.h != 0) {
                long j3 = (bnbVar.i * j2) / 1000000;
                bnbVar.e = j3;
                wz7 wz7Var = bnbVar.d;
                String str = smc.a;
                wz7Var.T(j3);
                bnbVar.h = (byte) 2;
            }
        }
    }

    @Override // cb4
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.a = eb4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        vz7 vz7Var = new vz7();
        if (vz7Var.a(yd3Var, true) && (vz7Var.a & 2) == 2) {
            int min = Math.min(vz7Var.e, 8);
            v68 v68Var = new v68(min);
            yd3Var.f(v68Var.a, 0, min, false);
            v68Var.N(0);
            if (v68Var.a() >= 5 && v68Var.A() == 127 && v68Var.C() == 1179402563) {
                this.b = new do4();
                return true;
            }
            v68Var.N(0);
            try {
                z = hef.c(1, v68Var, true);
            } catch (y68 unused) {
                z = false;
            }
            if (z) {
                this.b = new bzc();
            } else {
                v68Var.N(0);
                if (t28.e(v68Var, t28.o)) {
                    this.b = new t28();
                }
            }
            return true;
        }
        return false;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
