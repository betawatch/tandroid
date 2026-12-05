// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ox7 implements ea4 {
    public ga4 a;
    public ekb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            bd3 bd3Var = (bd3) fa4Var;
            if (!g(bd3Var)) {
                throw o48.a("Failed to determine bitstream type", null);
            }
            bd3Var.f = 0;
        }
        if (!this.c) {
            j9c e0 = this.a.e0(0, 1);
            this.a.B();
            ekb ekbVar = this.b;
            ekbVar.c = this.a;
            ekbVar.b = e0;
            ekbVar.d(true);
            this.c = true;
        }
        ekb ekbVar2 = this.b;
        qx7 qx7Var = ekbVar2.a;
        l48 l48Var = qx7Var.b;
        ekbVar2.b.getClass();
        String str = wjc.a;
        byte b2 = ekbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((bd3) fa4Var).l((int) ekbVar2.f, false);
                ekbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                xob.b();
                return 0;
            }
            bd3 bd3Var2 = (bd3) fa4Var;
            long o = ekbVar2.d.o(bd3Var2);
            if (o >= 0) {
                u21Var.a = o;
                return 1;
            }
            if (o < -1) {
                ekbVar2.a(-(o + 2));
            }
            if (!ekbVar2.l) {
                s5a D = ekbVar2.d.D();
                D.getClass();
                ekbVar2.c.m0(D);
                ekbVar2.b.d(D.h());
                ekbVar2.l = true;
            }
            if (ekbVar2.k <= 0 && !qx7Var.b(bd3Var2)) {
                ekbVar2.h = (byte) 3;
                return -1;
            }
            ekbVar2.k = 0L;
            long b3 = ekbVar2.b(l48Var);
            if (b3 >= 0) {
                long j = ekbVar2.g;
                if (j + b3 >= ekbVar2.e) {
                    ekbVar2.b.e(l48Var.c, l48Var);
                    ekbVar2.b.a((j * 1000000) / ekbVar2.i, 1, l48Var.c, 0, null);
                    ekbVar2.e = -1L;
                }
            }
            ekbVar2.g += b3;
            return 0;
        }
        while (true) {
            bd3 bd3Var3 = (bd3) fa4Var;
            if (!qx7Var.b(bd3Var3)) {
                ekbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = bd3Var3.d;
            long j3 = ekbVar2.f;
            ekbVar2.k = j2 - j3;
            if (ekbVar2.c(l48Var, j3, ekbVar2.j)) {
                ekbVar2.f = ((bd3) fa4Var).d;
            } else {
                mr4 mr4Var = (mr4) ekbVar2.j.b;
                ekbVar2.i = mr4Var.P;
                if (!ekbVar2.m) {
                    ekbVar2.b.g(mr4Var);
                    ekbVar2.m = true;
                }
                sz0 sz0Var = (sz0) ekbVar2.j.c;
                if (sz0Var != null) {
                    ekbVar2.d = sz0Var;
                } else {
                    long j4 = ((bd3) fa4Var).c;
                    if (j4 != -1) {
                        rx7 rx7Var = qx7Var.a;
                        boolean z = (rx7Var.a & 4) != 0;
                        long j5 = ekbVar2.f;
                        long j6 = rx7Var.d + rx7Var.e;
                        long j7 = rx7Var.b;
                        b = 2;
                        ekbVar2.d = new ke3(ekbVar2, j5, j4, j6, j7, z);
                        ekbVar2.h = b;
                        bArr = l48Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        l48Var.L(l48Var.c, Arrays.copyOf(bArr, Math.max(65025, l48Var.c)));
                        return 0;
                    }
                    ekbVar2.d = new lif((byte) 26);
                }
                b = 2;
                ekbVar2.h = b;
                bArr = l48Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        try {
            return g((bd3) fa4Var);
        } catch (o48 unused) {
            return false;
        }
    }

    @Override // ea4
    public final void d(long j, long j2) {
        ekb ekbVar = this.b;
        if (ekbVar != null) {
            qx7 qx7Var = ekbVar.a;
            rx7 rx7Var = qx7Var.a;
            rx7Var.a = (short) 0;
            rx7Var.b = 0L;
            rx7Var.c = (short) 0;
            rx7Var.d = 0;
            rx7Var.e = 0;
            qx7Var.b.K(0);
            qx7Var.c = -1;
            qx7Var.e = false;
            if (j == 0) {
                ekbVar.d(!ekbVar.l);
                return;
            }
            if (ekbVar.h != 0) {
                long j3 = (ekbVar.i * j2) / 1000000;
                ekbVar.e = j3;
                sx7 sx7Var = ekbVar.d;
                String str = wjc.a;
                sx7Var.p0(j3);
                ekbVar.h = (byte) 2;
            }
        }
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.a = ga4Var;
    }

    public final boolean g(bd3 bd3Var) {
        boolean z;
        rx7 rx7Var = new rx7();
        if (rx7Var.a(bd3Var, true) && (rx7Var.a & 2) == 2) {
            int min = Math.min(rx7Var.e, 8);
            l48 l48Var = new l48(min);
            bd3Var.d(l48Var.a, 0, min, false);
            l48Var.N(0);
            if (l48Var.a() >= 5 && l48Var.A() == 127 && l48Var.C() == 1179402563) {
                this.b = new hn4();
                return true;
            }
            l48Var.N(0);
            try {
                z = hbf.c(1, l48Var, true);
            } catch (o48 unused) {
                z = false;
            }
            if (z) {
                this.b = new dwc();
            } else {
                l48Var.N(0);
                if (i08.e(l48Var, i08.o)) {
                    this.b = new i08();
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
