// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pu7 implements e84 {
    public g84 a;
    public cab b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            ab3 ab3Var = (ab3) f84Var;
            if (!g(ab3Var)) {
                throw u18.a("Failed to determine bitstream type", null);
            }
            ab3Var.f = 0;
        }
        if (!this.c) {
            p8f D1 = this.a.D1(0, 1);
            this.a.J0();
            cab cabVar = this.b;
            cabVar.c = this.a;
            cabVar.b = D1;
            cabVar.d(true);
            this.c = true;
        }
        cab cabVar2 = this.b;
        ru7 ru7Var = cabVar2.a;
        r18 r18Var = ru7Var.b;
        cabVar2.b.getClass();
        String str = ojf.a;
        byte b2 = cabVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((ab3) f84Var).h((int) cabVar2.f, false);
                cabVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                fce.a();
                return 0;
            }
            ab3 ab3Var2 = (ab3) f84Var;
            long f = cabVar2.d.f(ab3Var2);
            if (f >= 0) {
                y21Var.a = f;
                return 1;
            }
            if (f < -1) {
                cabVar2.a(-(f + 2));
            }
            if (!cabVar2.l) {
                qy9 h = cabVar2.d.h();
                h.getClass();
                cabVar2.c.I1(h);
                cabVar2.b.d(h.h());
                cabVar2.l = true;
            }
            if (cabVar2.k <= 0 && !ru7Var.b(ab3Var2)) {
                cabVar2.h = (byte) 3;
                return -1;
            }
            cabVar2.k = 0L;
            long b3 = cabVar2.b(r18Var);
            if (b3 >= 0) {
                long j = cabVar2.g;
                if (j + b3 >= cabVar2.e) {
                    cabVar2.b.e(r18Var.c, r18Var);
                    cabVar2.b.a((j * 1000000) / cabVar2.i, 1, r18Var.c, 0, null);
                    cabVar2.e = -1L;
                }
            }
            cabVar2.g += b3;
            return 0;
        }
        while (true) {
            ab3 ab3Var3 = (ab3) f84Var;
            if (!ru7Var.b(ab3Var3)) {
                cabVar2.h = (byte) 3;
                return -1;
            }
            long j2 = ab3Var3.d;
            long j3 = cabVar2.f;
            cabVar2.k = j2 - j3;
            if (cabVar2.c(r18Var, j3, cabVar2.j)) {
                cabVar2.f = ((ab3) f84Var).d;
            } else {
                wo4 wo4Var = (wo4) cabVar2.j.b;
                cabVar2.i = wo4Var.P;
                if (!cabVar2.m) {
                    cabVar2.b.g(wo4Var);
                    cabVar2.m = true;
                }
                tz0 tz0Var = (tz0) cabVar2.j.c;
                if (tz0Var != null) {
                    cabVar2.d = tz0Var;
                } else {
                    long j4 = ((ab3) f84Var).c;
                    if (j4 != -1) {
                        su7 su7Var = ru7Var.a;
                        boolean z = (su7Var.a & 4) != 0;
                        long j5 = cabVar2.f;
                        long j6 = su7Var.d + su7Var.e;
                        long j7 = su7Var.b;
                        b = 2;
                        cabVar2.d = new jc3(cabVar2, j5, j4, j6, j7, z);
                        cabVar2.h = b;
                        bArr = r18Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        r18Var.L(r18Var.c, Arrays.copyOf(bArr, Math.max(65025, r18Var.c)));
                        return 0;
                    }
                    cabVar2.d = new fh5((byte) 28);
                }
                b = 2;
                cabVar2.h = b;
                bArr = r18Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        try {
            return g((ab3) f84Var);
        } catch (u18 unused) {
            return false;
        }
    }

    @Override // e84
    public final void d(long j, long j2) {
        cab cabVar = this.b;
        if (cabVar != null) {
            ru7 ru7Var = cabVar.a;
            su7 su7Var = ru7Var.a;
            su7Var.a = (short) 0;
            su7Var.b = 0L;
            su7Var.c = (short) 0;
            su7Var.d = 0;
            su7Var.e = 0;
            ru7Var.b.K(0);
            ru7Var.c = -1;
            ru7Var.e = false;
            if (j == 0) {
                cabVar.d(!cabVar.l);
                return;
            }
            if (cabVar.h != 0) {
                long j3 = (cabVar.i * j2) / 1000000;
                cabVar.e = j3;
                tu7 tu7Var = cabVar.d;
                String str = ojf.a;
                tu7Var.i(j3);
                cabVar.h = (byte) 2;
            }
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.a = g84Var;
    }

    public final boolean g(ab3 ab3Var) {
        boolean z;
        su7 su7Var = new su7();
        if (su7Var.a(ab3Var, true) && (su7Var.a & 2) == 2) {
            int min = Math.min(su7Var.e, 8);
            r18 r18Var = new r18(min);
            ab3Var.j(r18Var.a, 0, min, false);
            r18Var.N(0);
            if (r18Var.a() >= 5 && r18Var.A() == 127 && r18Var.C() == 1179402563) {
                this.b = new sk4();
                return true;
            }
            r18Var.N(0);
            try {
                z = ifi.c(1, r18Var, true);
            } catch (u18 unused) {
                z = false;
            }
            if (z) {
                this.b = new kxf();
            } else {
                r18Var.N(0);
                if (ox7.e(r18Var, ox7.o)) {
                    this.b = new ox7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
