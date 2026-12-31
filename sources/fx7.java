// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fx7 implements w94 {
    public y94 a;
    public lfb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            ec3 ec3Var = (ec3) x94Var;
            if (!g(ec3Var)) {
                throw k48.a("Failed to determine bitstream type", null);
            }
            ec3Var.f = 0;
        }
        if (!this.c) {
            m8f D1 = this.a.D1(0, 1);
            this.a.O0();
            lfb lfbVar = this.b;
            lfbVar.c = this.a;
            lfbVar.b = D1;
            lfbVar.d(true);
            this.c = true;
        }
        lfb lfbVar2 = this.b;
        hx7 hx7Var = lfbVar2.a;
        h48 h48Var = hx7Var.b;
        lfbVar2.b.getClass();
        String str = pjf.a;
        byte b2 = lfbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((ec3) x94Var).j((int) lfbVar2.f, false);
                lfbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                une.a();
                return 0;
            }
            ec3 ec3Var2 = (ec3) x94Var;
            long f = lfbVar2.d.f(ec3Var2);
            if (f >= 0) {
                d31Var.a = f;
                return 1;
            }
            if (f < -1) {
                lfbVar2.a(-(f + 2));
            }
            if (!lfbVar2.l) {
                a3a h = lfbVar2.d.h();
                h.getClass();
                lfbVar2.c.S1(h);
                lfbVar2.b.d(h.h());
                lfbVar2.l = true;
            }
            if (lfbVar2.k <= 0 && !hx7Var.b(ec3Var2)) {
                lfbVar2.h = (byte) 3;
                return -1;
            }
            lfbVar2.k = 0L;
            long b3 = lfbVar2.b(h48Var);
            if (b3 >= 0) {
                long j = lfbVar2.g;
                if (j + b3 >= lfbVar2.e) {
                    lfbVar2.b.e(h48Var.c, h48Var);
                    lfbVar2.b.a((j * 1000000) / lfbVar2.i, 1, h48Var.c, 0, null);
                    lfbVar2.e = -1L;
                }
            }
            lfbVar2.g += b3;
            return 0;
        }
        while (true) {
            ec3 ec3Var3 = (ec3) x94Var;
            if (!hx7Var.b(ec3Var3)) {
                lfbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = ec3Var3.d;
            long j3 = lfbVar2.f;
            lfbVar2.k = j2 - j3;
            if (lfbVar2.c(h48Var, j3, lfbVar2.j)) {
                lfbVar2.f = ((ec3) x94Var).d;
            } else {
                qq4 qq4Var = (qq4) lfbVar2.j.b;
                lfbVar2.i = qq4Var.P;
                if (!lfbVar2.m) {
                    lfbVar2.b.g(qq4Var);
                    lfbVar2.m = true;
                }
                yz0 yz0Var = (yz0) lfbVar2.j.c;
                if (yz0Var != null) {
                    lfbVar2.d = yz0Var;
                } else {
                    long j4 = ((ec3) x94Var).c;
                    if (j4 != -1) {
                        ix7 ix7Var = hx7Var.a;
                        boolean z = (ix7Var.a & 4) != 0;
                        long j5 = lfbVar2.f;
                        long j6 = ix7Var.d + ix7Var.e;
                        long j7 = ix7Var.b;
                        b = 2;
                        lfbVar2.d = new nd3(lfbVar2, j5, j4, j6, j7, z);
                        lfbVar2.h = b;
                        bArr = h48Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        h48Var.L(h48Var.c, Arrays.copyOf(bArr, Math.max(65025, h48Var.c)));
                        return 0;
                    }
                    lfbVar2.d = new bj5((byte) 28);
                }
                b = 2;
                lfbVar2.h = b;
                bArr = h48Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        try {
            return g((ec3) x94Var);
        } catch (k48 unused) {
            return false;
        }
    }

    @Override // w94
    public final void d(long j, long j2) {
        lfb lfbVar = this.b;
        if (lfbVar != null) {
            hx7 hx7Var = lfbVar.a;
            ix7 ix7Var = hx7Var.a;
            ix7Var.a = (short) 0;
            ix7Var.b = 0L;
            ix7Var.c = (short) 0;
            ix7Var.d = 0;
            ix7Var.e = 0;
            hx7Var.b.K(0);
            hx7Var.c = -1;
            hx7Var.e = false;
            if (j == 0) {
                lfbVar.d(!lfbVar.l);
                return;
            }
            if (lfbVar.h != 0) {
                long j3 = (lfbVar.i * j2) / 1000000;
                lfbVar.e = j3;
                jx7 jx7Var = lfbVar.d;
                String str = pjf.a;
                jx7Var.v(j3);
                lfbVar.h = (byte) 2;
            }
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.a = y94Var;
    }

    public final boolean g(ec3 ec3Var) {
        boolean z;
        ix7 ix7Var = new ix7();
        if (ix7Var.a(ec3Var, true) && (ix7Var.a & 2) == 2) {
            int min = Math.min(ix7Var.e, 8);
            h48 h48Var = new h48(min);
            ec3Var.f(h48Var.a, 0, min, false);
            h48Var.N(0);
            if (h48Var.a() >= 5 && h48Var.A() == 127 && h48Var.C() == 1179402563) {
                this.b = new lm4();
                return true;
            }
            h48Var.N(0);
            try {
                z = tei.c(1, h48Var, true);
            } catch (k48 unused) {
                z = false;
            }
            if (z) {
                this.b = new mxf();
            } else {
                h48Var.N(0);
                if (e08.e(h48Var, e08.o)) {
                    this.b = new e08();
                }
            }
            return true;
        }
        return false;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
