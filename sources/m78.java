// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m78 implements mf4 {
    public of4 a;
    public nwb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            pg3 pg3Var = (pg3) nf4Var;
            if (!g(pg3Var)) {
                throw we8.a("Failed to determine bitstream type", null);
            }
            pg3Var.f = 0;
        }
        if (!this.c) {
            z5e E0 = this.a.E0(0, 1);
            this.a.S();
            nwb nwbVar = this.b;
            nwbVar.c = this.a;
            nwbVar.b = E0;
            nwbVar.d(true);
            this.c = true;
        }
        nwb nwbVar2 = this.b;
        o78 o78Var = nwbVar2.a;
        te8 te8Var = o78Var.b;
        nwbVar2.b.getClass();
        String str = ghe.a;
        byte b2 = nwbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((pg3) nf4Var).j((int) nwbVar2.f, false);
                nwbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                dld.a();
                return 0;
            }
            pg3 pg3Var2 = (pg3) nf4Var;
            long s = nwbVar2.d.s(pg3Var2);
            if (s >= 0) {
                q41Var.a = s;
                return 1;
            }
            if (s < -1) {
                nwbVar2.a(-(s + 2));
            }
            if (!nwbVar2.l) {
                aha I = nwbVar2.d.I();
                I.getClass();
                nwbVar2.c.F0(I);
                nwbVar2.b.d(I.h());
                nwbVar2.l = true;
            }
            if (nwbVar2.k <= 0 && !o78Var.b(pg3Var2)) {
                nwbVar2.h = (byte) 3;
                return -1;
            }
            nwbVar2.k = 0L;
            long b3 = nwbVar2.b(te8Var);
            if (b3 >= 0) {
                long j = nwbVar2.g;
                if (j + b3 >= nwbVar2.e) {
                    nwbVar2.b.e(te8Var.c, te8Var);
                    nwbVar2.b.a((j * 1000000) / nwbVar2.i, 1, te8Var.c, 0, null);
                    nwbVar2.e = -1L;
                }
            }
            nwbVar2.g += b3;
            return 0;
        }
        while (true) {
            pg3 pg3Var3 = (pg3) nf4Var;
            if (!o78Var.b(pg3Var3)) {
                nwbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = pg3Var3.d;
            long j3 = nwbVar2.f;
            nwbVar2.k = j2 - j3;
            if (nwbVar2.c(te8Var, j3, nwbVar2.j)) {
                nwbVar2.f = ((pg3) nf4Var).d;
            } else {
                cx4 cx4Var = (cx4) nwbVar2.j.b;
                nwbVar2.i = cx4Var.P;
                if (!nwbVar2.m) {
                    nwbVar2.b.g(cx4Var);
                    nwbVar2.m = true;
                }
                k11 k11Var = (k11) nwbVar2.j.c;
                if (k11Var != null) {
                    nwbVar2.d = k11Var;
                } else {
                    long j4 = ((pg3) nf4Var).c;
                    if (j4 != -1) {
                        p78 p78Var = o78Var.a;
                        boolean z = (p78Var.a & 4) != 0;
                        long j5 = nwbVar2.f;
                        long j6 = p78Var.d + p78Var.e;
                        long j7 = p78Var.b;
                        b = 2;
                        nwbVar2.d = new yh3(nwbVar2, j5, j4, j6, j7, z);
                        nwbVar2.h = b;
                        bArr = te8Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        te8Var.L(te8Var.c, Arrays.copyOf(bArr, Math.max(65025, te8Var.c)));
                        return 0;
                    }
                    nwbVar2.d = new ceh((byte) 27);
                }
                b = 2;
                nwbVar2.h = b;
                bArr = te8Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        try {
            return g((pg3) nf4Var);
        } catch (we8 unused) {
            return false;
        }
    }

    @Override // mf4
    public final void d(long j, long j2) {
        nwb nwbVar = this.b;
        if (nwbVar != null) {
            o78 o78Var = nwbVar.a;
            p78 p78Var = o78Var.a;
            p78Var.a = (short) 0;
            p78Var.b = 0L;
            p78Var.c = (short) 0;
            p78Var.d = 0;
            p78Var.e = 0;
            o78Var.b.K(0);
            o78Var.c = -1;
            o78Var.e = false;
            if (j == 0) {
                nwbVar.d(!nwbVar.l);
                return;
            }
            if (nwbVar.h != 0) {
                long j3 = (nwbVar.i * j2) / 1000000;
                nwbVar.e = j3;
                q78 q78Var = nwbVar.d;
                String str = ghe.a;
                q78Var.a1(j3);
                nwbVar.h = (byte) 2;
            }
        }
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.a = of4Var;
    }

    public final boolean g(pg3 pg3Var) {
        boolean z;
        p78 p78Var = new p78();
        if (p78Var.a(pg3Var, true) && (p78Var.a & 2) == 2) {
            int min = Math.min(p78Var.e, 8);
            te8 te8Var = new te8(min);
            pg3Var.e(te8Var.a, 0, min, false);
            te8Var.N(0);
            if (te8Var.a() >= 5 && te8Var.A() == 127 && te8Var.C() == 1179402563) {
                this.b = new ts4();
                return true;
            }
            te8Var.N(0);
            try {
                z = dbh.c(1, te8Var, true);
            } catch (we8 unused) {
                z = false;
            }
            if (z) {
                this.b = new dve();
            } else {
                te8Var.N(0);
                if (oa8.e(te8Var, oa8.o)) {
                    this.b = new oa8();
                }
            }
            return true;
        }
        return false;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
