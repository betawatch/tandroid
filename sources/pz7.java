// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pz7 implements bb4 {
    public db4 a;
    public wmb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            yd3 yd3Var = (yd3) cb4Var;
            if (!g(yd3Var)) {
                throw v68.a("Failed to determine bitstream type", null);
            }
            yd3Var.f = 0;
        }
        if (!this.c) {
            dcc m0 = this.a.m0(0, 1);
            this.a.C();
            wmb wmbVar = this.b;
            wmbVar.c = this.a;
            wmbVar.b = m0;
            wmbVar.d(true);
            this.c = true;
        }
        wmb wmbVar2 = this.b;
        rz7 rz7Var = wmbVar2.a;
        s68 s68Var = rz7Var.b;
        wmbVar2.b.getClass();
        String str = nmc.a;
        byte b2 = wmbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((yd3) cb4Var).l((int) wmbVar2.f, false);
                wmbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                prb.a();
                return 0;
            }
            yd3 yd3Var2 = (yd3) cb4Var;
            long g = wmbVar2.d.g(yd3Var2);
            if (g >= 0) {
                e31Var.a = g;
                return 1;
            }
            if (g < -1) {
                wmbVar2.a(-(g + 2));
            }
            if (!wmbVar2.l) {
                x7a j = wmbVar2.d.j();
                j.getClass();
                wmbVar2.c.w0(j);
                wmbVar2.b.d(j.h());
                wmbVar2.l = true;
            }
            if (wmbVar2.k <= 0 && !rz7Var.b(yd3Var2)) {
                wmbVar2.h = (byte) 3;
                return -1;
            }
            wmbVar2.k = 0L;
            long b3 = wmbVar2.b(s68Var);
            if (b3 >= 0) {
                long j2 = wmbVar2.g;
                if (j2 + b3 >= wmbVar2.e) {
                    wmbVar2.b.e(s68Var.c, s68Var);
                    wmbVar2.b.a((j2 * 1000000) / wmbVar2.i, 1, s68Var.c, 0, null);
                    wmbVar2.e = -1L;
                }
            }
            wmbVar2.g += b3;
            return 0;
        }
        while (true) {
            yd3 yd3Var3 = (yd3) cb4Var;
            if (!rz7Var.b(yd3Var3)) {
                wmbVar2.h = (byte) 3;
                return -1;
            }
            long j3 = yd3Var3.d;
            long j4 = wmbVar2.f;
            wmbVar2.k = j3 - j4;
            if (wmbVar2.c(s68Var, j4, wmbVar2.j)) {
                wmbVar2.f = ((yd3) cb4Var).d;
            } else {
                hs4 hs4Var = (hs4) wmbVar2.j.b;
                wmbVar2.i = hs4Var.P;
                if (!wmbVar2.m) {
                    wmbVar2.b.g(hs4Var);
                    wmbVar2.m = true;
                }
                c01 c01Var = (c01) wmbVar2.j.c;
                if (c01Var != null) {
                    wmbVar2.d = c01Var;
                } else {
                    long j5 = ((yd3) cb4Var).c;
                    if (j5 != -1) {
                        sz7 sz7Var = rz7Var.a;
                        boolean z = (sz7Var.a & 4) != 0;
                        long j6 = wmbVar2.f;
                        long j7 = sz7Var.d + sz7Var.e;
                        long j8 = sz7Var.b;
                        b = 2;
                        wmbVar2.d = new hf3(wmbVar2, j6, j5, j7, j8, z);
                        wmbVar2.h = b;
                        bArr = s68Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        s68Var.L(s68Var.c, Arrays.copyOf(bArr, Math.max(65025, s68Var.c)));
                        return 0;
                    }
                    wmbVar2.d = new elf((byte) 26);
                }
                b = 2;
                wmbVar2.h = b;
                bArr = s68Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        try {
            return g((yd3) cb4Var);
        } catch (v68 unused) {
            return false;
        }
    }

    @Override // bb4
    public final void d(long j, long j2) {
        wmb wmbVar = this.b;
        if (wmbVar != null) {
            rz7 rz7Var = wmbVar.a;
            sz7 sz7Var = rz7Var.a;
            sz7Var.a = (short) 0;
            sz7Var.b = 0L;
            sz7Var.c = (short) 0;
            sz7Var.d = 0;
            sz7Var.e = 0;
            rz7Var.b.K(0);
            rz7Var.c = -1;
            rz7Var.e = false;
            if (j == 0) {
                wmbVar.d(!wmbVar.l);
                return;
            }
            if (wmbVar.h != 0) {
                long j3 = (wmbVar.i * j2) / 1000000;
                wmbVar.e = j3;
                tz7 tz7Var = wmbVar.d;
                String str = nmc.a;
                tz7Var.T(j3);
                wmbVar.h = (byte) 2;
            }
        }
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.a = db4Var;
    }

    public final boolean g(yd3 yd3Var) {
        boolean z;
        sz7 sz7Var = new sz7();
        if (sz7Var.a(yd3Var, true) && (sz7Var.a & 2) == 2) {
            int min = Math.min(sz7Var.e, 8);
            s68 s68Var = new s68(min);
            yd3Var.f(s68Var.a, 0, min, false);
            s68Var.N(0);
            if (s68Var.a() >= 5 && s68Var.A() == 127 && s68Var.C() == 1179402563) {
                this.b = new co4();
                return true;
            }
            s68Var.N(0);
            try {
                z = def.c(1, s68Var, true);
            } catch (v68 unused) {
                z = false;
            }
            if (z) {
                this.b = new xyc();
            } else {
                s68Var.N(0);
                if (p28.e(s68Var, p28.o)) {
                    this.b = new p28();
                }
            }
            return true;
        }
        return false;
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
