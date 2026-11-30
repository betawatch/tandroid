// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ct7 implements n84 {
    public p84 a;
    public lfb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            lb3 lb3Var = (lb3) o84Var;
            if (!g(lb3Var)) {
                throw e08.a("Failed to determine bitstream type", null);
            }
            lb3Var.f = 0;
        }
        if (!this.c) {
            o4c e0 = this.a.e0(0, 1);
            this.a.D();
            lfb lfbVar = this.b;
            lfbVar.c = this.a;
            lfbVar.b = e0;
            lfbVar.d(true);
            this.c = true;
        }
        lfb lfbVar2 = this.b;
        et7 et7Var = lfbVar2.a;
        b08 b08Var = et7Var.b;
        lfbVar2.b.getClass();
        String str = xec.a;
        byte b2 = lfbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((lb3) o84Var).m((int) lfbVar2.f, false);
                lfbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                wtb.g();
                return 0;
            }
            lb3 lb3Var2 = (lb3) o84Var;
            long p = lfbVar2.d.p(lb3Var2);
            if (p >= 0) {
                w11Var.a = p;
                return 1;
            }
            if (p < -1) {
                lfbVar2.a(-(p + 2));
            }
            if (!lfbVar2.l) {
                k1a C = lfbVar2.d.C();
                C.getClass();
                lfbVar2.c.m0(C);
                lfbVar2.b.d(C.h());
                lfbVar2.l = true;
            }
            if (lfbVar2.k <= 0 && !et7Var.b(lb3Var2)) {
                lfbVar2.h = (byte) 3;
                return -1;
            }
            lfbVar2.k = 0L;
            long b3 = lfbVar2.b(b08Var);
            if (b3 >= 0) {
                long j = lfbVar2.g;
                if (j + b3 >= lfbVar2.e) {
                    lfbVar2.b.e(b08Var.c, b08Var);
                    lfbVar2.b.a((j * 1000000) / lfbVar2.i, 1, b08Var.c, 0, null);
                    lfbVar2.e = -1L;
                }
            }
            lfbVar2.g += b3;
            return 0;
        }
        while (true) {
            lb3 lb3Var3 = (lb3) o84Var;
            if (!et7Var.b(lb3Var3)) {
                lfbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = lb3Var3.d;
            long j3 = lfbVar2.f;
            lfbVar2.k = j2 - j3;
            if (lfbVar2.c(b08Var, j3, lfbVar2.j)) {
                lfbVar2.f = ((lb3) o84Var).d;
            } else {
                ip4 ip4Var = (ip4) lfbVar2.j.b;
                lfbVar2.i = ip4Var.P;
                if (!lfbVar2.m) {
                    lfbVar2.b.g(ip4Var);
                    lfbVar2.m = true;
                }
                uy0 uy0Var = (uy0) lfbVar2.j.c;
                if (uy0Var != null) {
                    lfbVar2.d = uy0Var;
                } else {
                    long j4 = ((lb3) o84Var).c;
                    if (j4 != -1) {
                        ft7 ft7Var = et7Var.a;
                        boolean z = (ft7Var.a & 4) != 0;
                        long j5 = lfbVar2.f;
                        long j6 = ft7Var.d + ft7Var.e;
                        long j7 = ft7Var.b;
                        b = 2;
                        lfbVar2.d = new uc3(lfbVar2, j5, j4, j6, j7, z);
                        lfbVar2.h = b;
                        bArr = b08Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        b08Var.L(b08Var.c, Arrays.copyOf(bArr, Math.max(65025, b08Var.c)));
                        return 0;
                    }
                    lfbVar2.d = new cdf((byte) 26);
                }
                b = 2;
                lfbVar2.h = b;
                bArr = b08Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        try {
            return g((lb3) o84Var);
        } catch (e08 unused) {
            return false;
        }
    }

    @Override // n84
    public final void d(long j, long j2) {
        lfb lfbVar = this.b;
        if (lfbVar != null) {
            et7 et7Var = lfbVar.a;
            ft7 ft7Var = et7Var.a;
            ft7Var.a = (short) 0;
            ft7Var.b = 0L;
            ft7Var.c = (short) 0;
            ft7Var.d = 0;
            ft7Var.e = 0;
            et7Var.b.K(0);
            et7Var.c = -1;
            et7Var.e = false;
            if (j == 0) {
                lfbVar.d(!lfbVar.l);
                return;
            }
            if (lfbVar.h != 0) {
                long j3 = (lfbVar.i * j2) / 1000000;
                lfbVar.e = j3;
                gt7 gt7Var = lfbVar.d;
                String str = xec.a;
                gt7Var.p0(j3);
                lfbVar.h = (byte) 2;
            }
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.a = p84Var;
    }

    public final boolean g(lb3 lb3Var) {
        boolean z;
        ft7 ft7Var = new ft7();
        if (ft7Var.a(lb3Var, true) && (ft7Var.a & 2) == 2) {
            int min = Math.min(ft7Var.e, 8);
            b08 b08Var = new b08(min);
            lb3Var.d(b08Var.a, 0, min, false);
            b08Var.N(0);
            if (b08Var.a() >= 5 && b08Var.A() == 127 && b08Var.C() == 1179402563) {
                this.b = new bl4();
                return true;
            }
            b08Var.N(0);
            try {
                z = r5f.c(1, b08Var, true);
            } catch (e08 unused) {
                z = false;
            }
            if (z) {
                this.b = new erc();
            } else {
                b08Var.N(0);
                if (yv7.e(b08Var, yv7.o)) {
                    this.b = new yv7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
