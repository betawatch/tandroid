// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c68 implements pe4 {
    public re4 a;
    public tub b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            tf3 tf3Var = (tf3) qe4Var;
            if (!g(tf3Var)) {
                throw md8.a("Failed to determine bitstream type", null);
            }
            tf3Var.f = 0;
        }
        if (!this.c) {
            rkc I1 = this.a.I1(0, 1);
            this.a.E0();
            tub tubVar = this.b;
            tubVar.c = this.a;
            tubVar.b = I1;
            tubVar.d(true);
            this.c = true;
        }
        tub tubVar2 = this.b;
        e68 e68Var = tubVar2.a;
        jd8 jd8Var = e68Var.b;
        tubVar2.b.getClass();
        String str = ovc.a;
        byte b2 = tubVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((tf3) qe4Var).h((int) tubVar2.f, false);
                tubVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                wzb.a();
                return 0;
            }
            tf3 tf3Var2 = (tf3) qe4Var;
            long u = tubVar2.d.u(tf3Var2);
            if (u >= 0) {
                w31Var.a = u;
                return 1;
            }
            if (u < -1) {
                tubVar2.a(-(u + 2));
            }
            if (!tubVar2.l) {
                sfa N = tubVar2.d.N();
                N.getClass();
                tubVar2.c.S1(N);
                tubVar2.b.d(N.h());
                tubVar2.l = true;
            }
            if (tubVar2.k <= 0 && !e68Var.b(tf3Var2)) {
                tubVar2.h = (byte) 3;
                return -1;
            }
            tubVar2.k = 0L;
            long b3 = tubVar2.b(jd8Var);
            if (b3 >= 0) {
                long j = tubVar2.g;
                if (j + b3 >= tubVar2.e) {
                    tubVar2.b.e(jd8Var.c, jd8Var);
                    tubVar2.b.a((j * 1000000) / tubVar2.i, 1, jd8Var.c, 0, null);
                    tubVar2.e = -1L;
                }
            }
            tubVar2.g += b3;
            return 0;
        }
        while (true) {
            tf3 tf3Var3 = (tf3) qe4Var;
            if (!e68Var.b(tf3Var3)) {
                tubVar2.h = (byte) 3;
                return -1;
            }
            long j2 = tf3Var3.d;
            long j3 = tubVar2.f;
            tubVar2.k = j2 - j3;
            if (tubVar2.c(jd8Var, j3, tubVar2.j)) {
                tubVar2.f = ((tf3) qe4Var).d;
            } else {
                ew4 ew4Var = (ew4) tubVar2.j.b;
                tubVar2.i = ew4Var.P;
                if (!tubVar2.m) {
                    tubVar2.b.g(ew4Var);
                    tubVar2.m = true;
                }
                q01 q01Var = (q01) tubVar2.j.c;
                if (q01Var != null) {
                    tubVar2.d = q01Var;
                } else {
                    long j4 = ((tf3) qe4Var).c;
                    if (j4 != -1) {
                        f68 f68Var = e68Var.a;
                        boolean z = (f68Var.a & 4) != 0;
                        long j5 = tubVar2.f;
                        long j6 = f68Var.d + f68Var.e;
                        long j7 = f68Var.b;
                        b = 2;
                        tubVar2.d = new dh3(tubVar2, j5, j4, j6, j7, z);
                        tubVar2.h = b;
                        bArr = jd8Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        jd8Var.L(jd8Var.c, Arrays.copyOf(bArr, Math.max(65025, jd8Var.c)));
                        return 0;
                    }
                    tubVar2.d = new jsf((byte) 27);
                }
                b = 2;
                tubVar2.h = b;
                bArr = jd8Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        try {
            return g((tf3) qe4Var);
        } catch (md8 unused) {
            return false;
        }
    }

    @Override // pe4
    public final void d(long j, long j2) {
        tub tubVar = this.b;
        if (tubVar != null) {
            e68 e68Var = tubVar.a;
            f68 f68Var = e68Var.a;
            f68Var.a = (short) 0;
            f68Var.b = 0L;
            f68Var.c = (short) 0;
            f68Var.d = 0;
            f68Var.e = 0;
            e68Var.b.K(0);
            e68Var.c = -1;
            e68Var.e = false;
            if (j == 0) {
                tubVar.d(!tubVar.l);
                return;
            }
            if (tubVar.h != 0) {
                long j3 = (tubVar.i * j2) / 1000000;
                tubVar.e = j3;
                g68 g68Var = tubVar.d;
                String str = ovc.a;
                g68Var.m1(j3);
                tubVar.h = (byte) 2;
            }
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.a = re4Var;
    }

    public final boolean g(tf3 tf3Var) {
        boolean z;
        f68 f68Var = new f68();
        if (f68Var.a(tf3Var, true) && (f68Var.a & 2) == 2) {
            int min = Math.min(f68Var.e, 8);
            jd8 jd8Var = new jd8(min);
            tf3Var.l(jd8Var.a, 0, min, false);
            jd8Var.N(0);
            if (jd8Var.a() >= 5 && jd8Var.A() == 127 && jd8Var.C() == 1179402563) {
                this.b = new vr4();
                return true;
            }
            jd8Var.N(0);
            try {
                z = cpf.c(1, jd8Var, true);
            } catch (md8 unused) {
                z = false;
            }
            if (z) {
                this.b = new k9d();
            } else {
                jd8Var.N(0);
                if (d98.e(jd8Var, d98.o)) {
                    this.b = new d98();
                }
            }
            return true;
        }
        return false;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
