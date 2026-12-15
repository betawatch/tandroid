// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qz7 implements cb4 {
    public eb4 a;
    public zmb b;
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
                throw w68.a("Failed to determine bitstream type", null);
            }
            yd3Var.f = 0;
        }
        if (!this.c) {
            fcc m0 = this.a.m0(0, 1);
            this.a.C();
            zmb zmbVar = this.b;
            zmbVar.c = this.a;
            zmbVar.b = m0;
            zmbVar.d(true);
            this.c = true;
        }
        zmb zmbVar2 = this.b;
        sz7 sz7Var = zmbVar2.a;
        t68 t68Var = sz7Var.b;
        zmbVar2.b.getClass();
        String str = pmc.a;
        byte b2 = zmbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((yd3) db4Var).l((int) zmbVar2.f, false);
                zmbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                trb.a();
                return 0;
            }
            yd3 yd3Var2 = (yd3) db4Var;
            long g = zmbVar2.d.g(yd3Var2);
            if (g >= 0) {
                e31Var.a = g;
                return 1;
            }
            if (g < -1) {
                zmbVar2.a(-(g + 2));
            }
            if (!zmbVar2.l) {
                y7a j = zmbVar2.d.j();
                j.getClass();
                zmbVar2.c.w0(j);
                zmbVar2.b.d(j.h());
                zmbVar2.l = true;
            }
            if (zmbVar2.k <= 0 && !sz7Var.b(yd3Var2)) {
                zmbVar2.h = (byte) 3;
                return -1;
            }
            zmbVar2.k = 0L;
            long b3 = zmbVar2.b(t68Var);
            if (b3 >= 0) {
                long j2 = zmbVar2.g;
                if (j2 + b3 >= zmbVar2.e) {
                    zmbVar2.b.e(t68Var.c, t68Var);
                    zmbVar2.b.a((j2 * 1000000) / zmbVar2.i, 1, t68Var.c, 0, null);
                    zmbVar2.e = -1L;
                }
            }
            zmbVar2.g += b3;
            return 0;
        }
        while (true) {
            yd3 yd3Var3 = (yd3) db4Var;
            if (!sz7Var.b(yd3Var3)) {
                zmbVar2.h = (byte) 3;
                return -1;
            }
            long j3 = yd3Var3.d;
            long j4 = zmbVar2.f;
            zmbVar2.k = j3 - j4;
            if (zmbVar2.c(t68Var, j4, zmbVar2.j)) {
                zmbVar2.f = ((yd3) db4Var).d;
            } else {
                is4 is4Var = (is4) zmbVar2.j.b;
                zmbVar2.i = is4Var.P;
                if (!zmbVar2.m) {
                    zmbVar2.b.g(is4Var);
                    zmbVar2.m = true;
                }
                c01 c01Var = (c01) zmbVar2.j.c;
                if (c01Var != null) {
                    zmbVar2.d = c01Var;
                } else {
                    long j5 = ((yd3) db4Var).c;
                    if (j5 != -1) {
                        tz7 tz7Var = sz7Var.a;
                        boolean z = (tz7Var.a & 4) != 0;
                        long j6 = zmbVar2.f;
                        long j7 = tz7Var.d + tz7Var.e;
                        long j8 = tz7Var.b;
                        b = 2;
                        zmbVar2.d = new hf3(zmbVar2, j6, j5, j7, j8, z);
                        zmbVar2.h = b;
                        bArr = t68Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        t68Var.L(t68Var.c, Arrays.copyOf(bArr, Math.max(65025, t68Var.c)));
                        return 0;
                    }
                    zmbVar2.d = new glf((byte) 26);
                }
                b = 2;
                zmbVar2.h = b;
                bArr = t68Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        try {
            return g((yd3) db4Var);
        } catch (w68 unused) {
            return false;
        }
    }

    @Override // cb4
    public final void d(long j, long j2) {
        zmb zmbVar = this.b;
        if (zmbVar != null) {
            sz7 sz7Var = zmbVar.a;
            tz7 tz7Var = sz7Var.a;
            tz7Var.a = (short) 0;
            tz7Var.b = 0L;
            tz7Var.c = (short) 0;
            tz7Var.d = 0;
            tz7Var.e = 0;
            sz7Var.b.K(0);
            sz7Var.c = -1;
            sz7Var.e = false;
            if (j == 0) {
                zmbVar.d(!zmbVar.l);
                return;
            }
            if (zmbVar.h != 0) {
                long j3 = (zmbVar.i * j2) / 1000000;
                zmbVar.e = j3;
                uz7 uz7Var = zmbVar.d;
                String str = pmc.a;
                uz7Var.T(j3);
                zmbVar.h = (byte) 2;
            }
        }
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.a = eb4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        tz7 tz7Var = new tz7();
        if (tz7Var.a(yd3Var, true) && (tz7Var.a & 2) == 2) {
            int min = Math.min(tz7Var.e, 8);
            t68 t68Var = new t68(min);
            yd3Var.f(t68Var.a, 0, min, false);
            t68Var.N(0);
            if (t68Var.a() >= 5 && t68Var.A() == 127 && t68Var.C() == 1179402563) {
                this.b = new do4();
                return true;
            }
            t68Var.N(0);
            try {
                z = fef.c(1, t68Var, true);
            } catch (w68 unused) {
                z = false;
            }
            if (z) {
                this.b = new zyc();
            } else {
                t68Var.N(0);
                if (q28.e(t68Var, q28.o)) {
                    this.b = new q28();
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
