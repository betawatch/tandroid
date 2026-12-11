// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ny7 implements la4 {
    public na4 a;
    public dlb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            kd3 kd3Var = (kd3) ma4Var;
            if (!g(kd3Var)) {
                throw r58.a("Failed to determine bitstream type", null);
            }
            kd3Var.f = 0;
        }
        if (!this.c) {
            dac o0 = this.a.o0(0, 1);
            this.a.B();
            dlb dlbVar = this.b;
            dlbVar.c = this.a;
            dlbVar.b = o0;
            dlbVar.d(true);
            this.c = true;
        }
        dlb dlbVar2 = this.b;
        py7 py7Var = dlbVar2.a;
        o58 o58Var = py7Var.b;
        dlbVar2.b.getClass();
        String str = nkc.a;
        byte b2 = dlbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((kd3) ma4Var).l((int) dlbVar2.f, false);
                dlbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                xpb.b();
                return 0;
            }
            kd3 kd3Var2 = (kd3) ma4Var;
            long o = dlbVar2.d.o(kd3Var2);
            if (o >= 0) {
                e31Var.a = o;
                return 1;
            }
            if (o < -1) {
                dlbVar2.a(-(o + 2));
            }
            if (!dlbVar2.l) {
                q6a C = dlbVar2.d.C();
                C.getClass();
                dlbVar2.c.Q0(C);
                dlbVar2.b.d(C.h());
                dlbVar2.l = true;
            }
            if (dlbVar2.k <= 0 && !py7Var.b(kd3Var2)) {
                dlbVar2.h = (byte) 3;
                return -1;
            }
            dlbVar2.k = 0L;
            long b3 = dlbVar2.b(o58Var);
            if (b3 >= 0) {
                long j = dlbVar2.g;
                if (j + b3 >= dlbVar2.e) {
                    dlbVar2.b.e(o58Var.c, o58Var);
                    dlbVar2.b.a((j * 1000000) / dlbVar2.i, 1, o58Var.c, 0, null);
                    dlbVar2.e = -1L;
                }
            }
            dlbVar2.g += b3;
            return 0;
        }
        while (true) {
            kd3 kd3Var3 = (kd3) ma4Var;
            if (!py7Var.b(kd3Var3)) {
                dlbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = kd3Var3.d;
            long j3 = dlbVar2.f;
            dlbVar2.k = j2 - j3;
            if (dlbVar2.c(o58Var, j3, dlbVar2.j)) {
                dlbVar2.f = ((kd3) ma4Var).d;
            } else {
                sr4 sr4Var = (sr4) dlbVar2.j.b;
                dlbVar2.i = sr4Var.P;
                if (!dlbVar2.m) {
                    dlbVar2.b.g(sr4Var);
                    dlbVar2.m = true;
                }
                c01 c01Var = (c01) dlbVar2.j.c;
                if (c01Var != null) {
                    dlbVar2.d = c01Var;
                } else {
                    long j4 = ((kd3) ma4Var).c;
                    if (j4 != -1) {
                        qy7 qy7Var = py7Var.a;
                        boolean z = (qy7Var.a & 4) != 0;
                        long j5 = dlbVar2.f;
                        long j6 = qy7Var.d + qy7Var.e;
                        long j7 = qy7Var.b;
                        b = 2;
                        dlbVar2.d = new te3(dlbVar2, j5, j4, j6, j7, z);
                        dlbVar2.h = b;
                        bArr = o58Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        o58Var.L(o58Var.c, Arrays.copyOf(bArr, Math.max(65025, o58Var.c)));
                        return 0;
                    }
                    dlbVar2.d = new cjf((byte) 26);
                }
                b = 2;
                dlbVar2.h = b;
                bArr = o58Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        try {
            return g((kd3) ma4Var);
        } catch (r58 unused) {
            return false;
        }
    }

    @Override // la4
    public final void d(long j, long j2) {
        dlb dlbVar = this.b;
        if (dlbVar != null) {
            py7 py7Var = dlbVar.a;
            qy7 qy7Var = py7Var.a;
            qy7Var.a = (short) 0;
            qy7Var.b = 0L;
            qy7Var.c = (short) 0;
            qy7Var.d = 0;
            qy7Var.e = 0;
            py7Var.b.K(0);
            py7Var.c = -1;
            py7Var.e = false;
            if (j == 0) {
                dlbVar.d(!dlbVar.l);
                return;
            }
            if (dlbVar.h != 0) {
                long j3 = (dlbVar.i * j2) / 1000000;
                dlbVar.e = j3;
                ry7 ry7Var = dlbVar.d;
                String str = nkc.a;
                ry7Var.h0(j3);
                dlbVar.h = (byte) 2;
            }
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.a = na4Var;
    }

    public final boolean g(kd3 kd3Var) {
        boolean z;
        qy7 qy7Var = new qy7();
        if (qy7Var.a(kd3Var, true) && (qy7Var.a & 2) == 2) {
            int min = Math.min(qy7Var.e, 8);
            o58 o58Var = new o58(min);
            kd3Var.d(o58Var.a, 0, min, false);
            o58Var.N(0);
            if (o58Var.a() >= 5 && o58Var.A() == 127 && o58Var.C() == 1179402563) {
                this.b = new mn4();
                return true;
            }
            o58Var.N(0);
            try {
                z = zbf.c(1, o58Var, true);
            } catch (r58 unused) {
                z = false;
            }
            if (z) {
                this.b = new vwc();
            } else {
                o58Var.N(0);
                if (j18.e(o58Var, j18.o)) {
                    this.b = new j18();
                }
            }
            return true;
        }
        return false;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
