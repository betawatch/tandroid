// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ov7 implements l94 {
    public n94 a;
    public xhb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            ic3 ic3Var = (ic3) m94Var;
            if (!g(ic3Var)) {
                throw p28.a("Failed to determine bitstream type", null);
            }
            ic3Var.f = 0;
        }
        if (!this.c) {
            a7c c0 = this.a.c0(0, 1);
            this.a.B();
            xhb xhbVar = this.b;
            xhbVar.c = this.a;
            xhbVar.b = c0;
            xhbVar.d(true);
            this.c = true;
        }
        xhb xhbVar2 = this.b;
        qv7 qv7Var = xhbVar2.a;
        m28 m28Var = qv7Var.b;
        xhbVar2.b.getClass();
        String str = jhc.a;
        byte b2 = xhbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((ic3) m94Var).l((int) xhbVar2.f, false);
                xhbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                qmb.c();
                return 0;
            }
            ic3 ic3Var2 = (ic3) m94Var;
            long p = xhbVar2.d.p(ic3Var2);
            if (p >= 0) {
                h21Var.a = p;
                return 1;
            }
            if (p < -1) {
                xhbVar2.a(-(p + 2));
            }
            if (!xhbVar2.l) {
                t3a D = xhbVar2.d.D();
                D.getClass();
                xhbVar2.c.f0(D);
                xhbVar2.b.d(D.h());
                xhbVar2.l = true;
            }
            if (xhbVar2.k <= 0 && !qv7Var.b(ic3Var2)) {
                xhbVar2.h = (byte) 3;
                return -1;
            }
            xhbVar2.k = 0L;
            long b3 = xhbVar2.b(m28Var);
            if (b3 >= 0) {
                long j = xhbVar2.g;
                if (j + b3 >= xhbVar2.e) {
                    xhbVar2.b.e(m28Var.c, m28Var);
                    xhbVar2.b.a((j * 1000000) / xhbVar2.i, 1, m28Var.c, 0, null);
                    xhbVar2.e = -1L;
                }
            }
            xhbVar2.g += b3;
            return 0;
        }
        while (true) {
            ic3 ic3Var3 = (ic3) m94Var;
            if (!qv7Var.b(ic3Var3)) {
                xhbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = ic3Var3.d;
            long j3 = xhbVar2.f;
            xhbVar2.k = j2 - j3;
            if (xhbVar2.c(m28Var, j3, xhbVar2.j)) {
                xhbVar2.f = ((ic3) m94Var).d;
            } else {
                kq4 kq4Var = (kq4) xhbVar2.j.b;
                xhbVar2.i = kq4Var.P;
                if (!xhbVar2.m) {
                    xhbVar2.b.g(kq4Var);
                    xhbVar2.m = true;
                }
                fz0 fz0Var = (fz0) xhbVar2.j.c;
                if (fz0Var != null) {
                    xhbVar2.d = fz0Var;
                } else {
                    long j4 = ((ic3) m94Var).c;
                    if (j4 != -1) {
                        rv7 rv7Var = qv7Var.a;
                        boolean z = (rv7Var.a & 4) != 0;
                        long j5 = xhbVar2.f;
                        long j6 = rv7Var.d + rv7Var.e;
                        long j7 = rv7Var.b;
                        b = 2;
                        xhbVar2.d = new rd3(xhbVar2, j5, j4, j6, j7, z);
                        xhbVar2.h = b;
                        bArr = m28Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        m28Var.L(m28Var.c, Arrays.copyOf(bArr, Math.max(65025, m28Var.c)));
                        return 0;
                    }
                    xhbVar2.d = new wff((byte) 26);
                }
                b = 2;
                xhbVar2.h = b;
                bArr = m28Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        try {
            return g((ic3) m94Var);
        } catch (p28 unused) {
            return false;
        }
    }

    @Override // l94
    public final void d(long j, long j2) {
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            qv7 qv7Var = xhbVar.a;
            rv7 rv7Var = qv7Var.a;
            rv7Var.a = (short) 0;
            rv7Var.b = 0L;
            rv7Var.c = (short) 0;
            rv7Var.d = 0;
            rv7Var.e = 0;
            qv7Var.b.K(0);
            qv7Var.c = -1;
            qv7Var.e = false;
            if (j == 0) {
                xhbVar.d(!xhbVar.l);
                return;
            }
            if (xhbVar.h != 0) {
                long j3 = (xhbVar.i * j2) / 1000000;
                xhbVar.e = j3;
                sv7 sv7Var = xhbVar.d;
                String str = jhc.a;
                sv7Var.n0(j3);
                xhbVar.h = (byte) 2;
            }
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.a = n94Var;
    }

    public final boolean g(ic3 ic3Var) {
        boolean z;
        rv7 rv7Var = new rv7();
        if (rv7Var.a(ic3Var, true) && (rv7Var.a & 2) == 2) {
            int min = Math.min(rv7Var.e, 8);
            m28 m28Var = new m28(min);
            ic3Var.d(m28Var.a, 0, min, false);
            m28Var.N(0);
            if (m28Var.a() >= 5 && m28Var.A() == 127 && m28Var.C() == 1179402563) {
                this.b = new em4();
                return true;
            }
            m28Var.N(0);
            try {
                z = o8f.c(1, m28Var, true);
            } catch (p28 unused) {
                z = false;
            }
            if (z) {
                this.b = new rtc();
            } else {
                m28Var.N(0);
                if (jy7.e(m28Var, jy7.o)) {
                    this.b = new jy7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
