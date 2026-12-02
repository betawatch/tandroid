// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pv7 implements k94 {
    public m94 a;
    public yhb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            ic3 ic3Var = (ic3) l94Var;
            if (!g(ic3Var)) {
                throw q28.a("Failed to determine bitstream type", null);
            }
            ic3Var.f = 0;
        }
        if (!this.c) {
            c7c c0 = this.a.c0(0, 1);
            this.a.B();
            yhb yhbVar = this.b;
            yhbVar.c = this.a;
            yhbVar.b = c0;
            yhbVar.d(true);
            this.c = true;
        }
        yhb yhbVar2 = this.b;
        rv7 rv7Var = yhbVar2.a;
        n28 n28Var = rv7Var.b;
        yhbVar2.b.getClass();
        String str = mhc.a;
        byte b2 = yhbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((ic3) l94Var).l((int) yhbVar2.f, false);
                yhbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                rmb.c();
                return 0;
            }
            ic3 ic3Var2 = (ic3) l94Var;
            long p = yhbVar2.d.p(ic3Var2);
            if (p >= 0) {
                h21Var.a = p;
                return 1;
            }
            if (p < -1) {
                yhbVar2.a(-(p + 2));
            }
            if (!yhbVar2.l) {
                u3a D = yhbVar2.d.D();
                D.getClass();
                yhbVar2.c.f0(D);
                yhbVar2.b.d(D.h());
                yhbVar2.l = true;
            }
            if (yhbVar2.k <= 0 && !rv7Var.b(ic3Var2)) {
                yhbVar2.h = (byte) 3;
                return -1;
            }
            yhbVar2.k = 0L;
            long b3 = yhbVar2.b(n28Var);
            if (b3 >= 0) {
                long j = yhbVar2.g;
                if (j + b3 >= yhbVar2.e) {
                    yhbVar2.b.e(n28Var.c, n28Var);
                    yhbVar2.b.a((j * 1000000) / yhbVar2.i, 1, n28Var.c, 0, null);
                    yhbVar2.e = -1L;
                }
            }
            yhbVar2.g += b3;
            return 0;
        }
        while (true) {
            ic3 ic3Var3 = (ic3) l94Var;
            if (!rv7Var.b(ic3Var3)) {
                yhbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = ic3Var3.d;
            long j3 = yhbVar2.f;
            yhbVar2.k = j2 - j3;
            if (yhbVar2.c(n28Var, j3, yhbVar2.j)) {
                yhbVar2.f = ((ic3) l94Var).d;
            } else {
                jq4 jq4Var = (jq4) yhbVar2.j.b;
                yhbVar2.i = jq4Var.P;
                if (!yhbVar2.m) {
                    yhbVar2.b.g(jq4Var);
                    yhbVar2.m = true;
                }
                fz0 fz0Var = (fz0) yhbVar2.j.c;
                if (fz0Var != null) {
                    yhbVar2.d = fz0Var;
                } else {
                    long j4 = ((ic3) l94Var).c;
                    if (j4 != -1) {
                        sv7 sv7Var = rv7Var.a;
                        boolean z = (sv7Var.a & 4) != 0;
                        long j5 = yhbVar2.f;
                        long j6 = sv7Var.d + sv7Var.e;
                        long j7 = sv7Var.b;
                        b = 2;
                        yhbVar2.d = new rd3(yhbVar2, j5, j4, j6, j7, z);
                        yhbVar2.h = b;
                        bArr = n28Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        n28Var.L(n28Var.c, Arrays.copyOf(bArr, Math.max(65025, n28Var.c)));
                        return 0;
                    }
                    yhbVar2.d = new xff((byte) 26);
                }
                b = 2;
                yhbVar2.h = b;
                bArr = n28Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        try {
            return g((ic3) l94Var);
        } catch (q28 unused) {
            return false;
        }
    }

    @Override // k94
    public final void d(long j, long j2) {
        yhb yhbVar = this.b;
        if (yhbVar != null) {
            rv7 rv7Var = yhbVar.a;
            sv7 sv7Var = rv7Var.a;
            sv7Var.a = (short) 0;
            sv7Var.b = 0L;
            sv7Var.c = (short) 0;
            sv7Var.d = 0;
            sv7Var.e = 0;
            rv7Var.b.K(0);
            rv7Var.c = -1;
            rv7Var.e = false;
            if (j == 0) {
                yhbVar.d(!yhbVar.l);
                return;
            }
            if (yhbVar.h != 0) {
                long j3 = (yhbVar.i * j2) / 1000000;
                yhbVar.e = j3;
                tv7 tv7Var = yhbVar.d;
                String str = mhc.a;
                tv7Var.n0(j3);
                yhbVar.h = (byte) 2;
            }
        }
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.a = m94Var;
    }

    public final boolean g(ic3 ic3Var) {
        boolean z;
        sv7 sv7Var = new sv7();
        if (sv7Var.a(ic3Var, true) && (sv7Var.a & 2) == 2) {
            int min = Math.min(sv7Var.e, 8);
            n28 n28Var = new n28(min);
            ic3Var.d(n28Var.a, 0, min, false);
            n28Var.N(0);
            if (n28Var.a() >= 5 && n28Var.A() == 127 && n28Var.C() == 1179402563) {
                this.b = new dm4();
                return true;
            }
            n28Var.N(0);
            try {
                z = p8f.c(1, n28Var, true);
            } catch (q28 unused) {
                z = false;
            }
            if (z) {
                this.b = new ttc();
            } else {
                n28Var.N(0);
                if (ky7.e(n28Var, ky7.o)) {
                    this.b = new ky7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
