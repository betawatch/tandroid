// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ku7 implements p84 {
    public r84 a;
    public sgb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            ob3 ob3Var = (ob3) q84Var;
            if (!g(ob3Var)) {
                throw l18.a("Failed to determine bitstream type", null);
            }
            ob3Var.f = 0;
        }
        if (!this.c) {
            v5c e0 = this.a.e0(0, 1);
            this.a.C();
            sgb sgbVar = this.b;
            sgbVar.c = this.a;
            sgbVar.b = e0;
            sgbVar.d(true);
            this.c = true;
        }
        sgb sgbVar2 = this.b;
        mu7 mu7Var = sgbVar2.a;
        i18 i18Var = mu7Var.b;
        sgbVar2.b.getClass();
        String str = egc.a;
        byte b2 = sgbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((ob3) q84Var).m((int) sgbVar2.f, false);
                sgbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                llb.c();
                return 0;
            }
            ob3 ob3Var2 = (ob3) q84Var;
            long p = sgbVar2.d.p(ob3Var2);
            if (p >= 0) {
                w11Var.a = p;
                return 1;
            }
            if (p < -1) {
                sgbVar2.a(-(p + 2));
            }
            if (!sgbVar2.l) {
                r2a D = sgbVar2.d.D();
                D.getClass();
                sgbVar2.c.m0(D);
                sgbVar2.b.d(D.h());
                sgbVar2.l = true;
            }
            if (sgbVar2.k <= 0 && !mu7Var.b(ob3Var2)) {
                sgbVar2.h = (byte) 3;
                return -1;
            }
            sgbVar2.k = 0L;
            long b3 = sgbVar2.b(i18Var);
            if (b3 >= 0) {
                long j = sgbVar2.g;
                if (j + b3 >= sgbVar2.e) {
                    sgbVar2.b.e(i18Var.c, i18Var);
                    sgbVar2.b.a((j * 1000000) / sgbVar2.i, 1, i18Var.c, 0, null);
                    sgbVar2.e = -1L;
                }
            }
            sgbVar2.g += b3;
            return 0;
        }
        while (true) {
            ob3 ob3Var3 = (ob3) q84Var;
            if (!mu7Var.b(ob3Var3)) {
                sgbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = ob3Var3.d;
            long j3 = sgbVar2.f;
            sgbVar2.k = j2 - j3;
            if (sgbVar2.c(i18Var, j3, sgbVar2.j)) {
                sgbVar2.f = ((ob3) q84Var).d;
            } else {
                np4 np4Var = (np4) sgbVar2.j.b;
                sgbVar2.i = np4Var.P;
                if (!sgbVar2.m) {
                    sgbVar2.b.g(np4Var);
                    sgbVar2.m = true;
                }
                uy0 uy0Var = (uy0) sgbVar2.j.c;
                if (uy0Var != null) {
                    sgbVar2.d = uy0Var;
                } else {
                    long j4 = ((ob3) q84Var).c;
                    if (j4 != -1) {
                        nu7 nu7Var = mu7Var.a;
                        boolean z = (nu7Var.a & 4) != 0;
                        long j5 = sgbVar2.f;
                        long j6 = nu7Var.d + nu7Var.e;
                        long j7 = nu7Var.b;
                        b = 2;
                        sgbVar2.d = new xc3(sgbVar2, j5, j4, j6, j7, z);
                        sgbVar2.h = b;
                        bArr = i18Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        i18Var.L(i18Var.c, Arrays.copyOf(bArr, Math.max(65025, i18Var.c)));
                        return 0;
                    }
                    sgbVar2.d = new uef((byte) 26);
                }
                b = 2;
                sgbVar2.h = b;
                bArr = i18Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        try {
            return g((ob3) q84Var);
        } catch (l18 unused) {
            return false;
        }
    }

    @Override // p84
    public final void d(long j, long j2) {
        sgb sgbVar = this.b;
        if (sgbVar != null) {
            mu7 mu7Var = sgbVar.a;
            nu7 nu7Var = mu7Var.a;
            nu7Var.a = (short) 0;
            nu7Var.b = 0L;
            nu7Var.c = (short) 0;
            nu7Var.d = 0;
            nu7Var.e = 0;
            mu7Var.b.K(0);
            mu7Var.c = -1;
            mu7Var.e = false;
            if (j == 0) {
                sgbVar.d(!sgbVar.l);
                return;
            }
            if (sgbVar.h != 0) {
                long j3 = (sgbVar.i * j2) / 1000000;
                sgbVar.e = j3;
                ou7 ou7Var = sgbVar.d;
                String str = egc.a;
                ou7Var.p0(j3);
                sgbVar.h = (byte) 2;
            }
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.a = r84Var;
    }

    public final boolean g(ob3 ob3Var) {
        boolean z;
        nu7 nu7Var = new nu7();
        if (nu7Var.a(ob3Var, true) && (nu7Var.a & 2) == 2) {
            int min = Math.min(nu7Var.e, 8);
            i18 i18Var = new i18(min);
            ob3Var.d(i18Var.a, 0, min, false);
            i18Var.N(0);
            if (i18Var.a() >= 5 && i18Var.A() == 127 && i18Var.C() == 1179402563) {
                this.b = new gl4();
                return true;
            }
            i18Var.N(0);
            try {
                z = k7f.c(1, i18Var, true);
            } catch (l18 unused) {
                z = false;
            }
            if (z) {
                this.b = new osc();
            } else {
                i18Var.N(0);
                if (fx7.e(i18Var, fx7.o)) {
                    this.b = new fx7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
