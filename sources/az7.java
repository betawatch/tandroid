// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class az7 implements ma4 {
    public oa4 a;
    public ilb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            md3 md3Var = (md3) na4Var;
            if (!g(md3Var)) {
                throw c68.a("Failed to determine bitstream type", null);
            }
            md3Var.f = 0;
        }
        if (!this.c) {
            jac m0 = this.a.m0(0, 1);
            this.a.A();
            ilb ilbVar = this.b;
            ilbVar.c = this.a;
            ilbVar.b = m0;
            ilbVar.d(true);
            this.c = true;
        }
        ilb ilbVar2 = this.b;
        cz7 cz7Var = ilbVar2.a;
        z58 z58Var = cz7Var.b;
        ilbVar2.b.getClass();
        String str = wkc.a;
        byte b2 = ilbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((md3) na4Var).l((int) ilbVar2.f, false);
                ilbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                bqb.b();
                return 0;
            }
            md3 md3Var2 = (md3) na4Var;
            long o = ilbVar2.d.o(md3Var2);
            if (o >= 0) {
                e31Var.a = o;
                return 1;
            }
            if (o < -1) {
                ilbVar2.a(-(o + 2));
            }
            if (!ilbVar2.l) {
                w6a C = ilbVar2.d.C();
                C.getClass();
                ilbVar2.c.x0(C);
                ilbVar2.b.d(C.h());
                ilbVar2.l = true;
            }
            if (ilbVar2.k <= 0 && !cz7Var.b(md3Var2)) {
                ilbVar2.h = (byte) 3;
                return -1;
            }
            ilbVar2.k = 0L;
            long b3 = ilbVar2.b(z58Var);
            if (b3 >= 0) {
                long j = ilbVar2.g;
                if (j + b3 >= ilbVar2.e) {
                    ilbVar2.b.e(z58Var.c, z58Var);
                    ilbVar2.b.a((j * 1000000) / ilbVar2.i, 1, z58Var.c, 0, null);
                    ilbVar2.e = -1L;
                }
            }
            ilbVar2.g += b3;
            return 0;
        }
        while (true) {
            md3 md3Var3 = (md3) na4Var;
            if (!cz7Var.b(md3Var3)) {
                ilbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = md3Var3.d;
            long j3 = ilbVar2.f;
            ilbVar2.k = j2 - j3;
            if (ilbVar2.c(z58Var, j3, ilbVar2.j)) {
                ilbVar2.f = ((md3) na4Var).d;
            } else {
                ur4 ur4Var = (ur4) ilbVar2.j.b;
                ilbVar2.i = ur4Var.P;
                if (!ilbVar2.m) {
                    ilbVar2.b.g(ur4Var);
                    ilbVar2.m = true;
                }
                c01 c01Var = (c01) ilbVar2.j.c;
                if (c01Var != null) {
                    ilbVar2.d = c01Var;
                } else {
                    long j4 = ((md3) na4Var).c;
                    if (j4 != -1) {
                        dz7 dz7Var = cz7Var.a;
                        boolean z = (dz7Var.a & 4) != 0;
                        long j5 = ilbVar2.f;
                        long j6 = dz7Var.d + dz7Var.e;
                        long j7 = dz7Var.b;
                        b = 2;
                        ilbVar2.d = new ve3(ilbVar2, j5, j4, j6, j7, z);
                        ilbVar2.h = b;
                        bArr = z58Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        z58Var.L(z58Var.c, Arrays.copyOf(bArr, Math.max(65025, z58Var.c)));
                        return 0;
                    }
                    ilbVar2.d = new kjf((byte) 26);
                }
                b = 2;
                ilbVar2.h = b;
                bArr = z58Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        try {
            return g((md3) na4Var);
        } catch (c68 unused) {
            return false;
        }
    }

    @Override // ma4
    public final void d(long j, long j2) {
        ilb ilbVar = this.b;
        if (ilbVar != null) {
            cz7 cz7Var = ilbVar.a;
            dz7 dz7Var = cz7Var.a;
            dz7Var.a = (short) 0;
            dz7Var.b = 0L;
            dz7Var.c = (short) 0;
            dz7Var.d = 0;
            dz7Var.e = 0;
            cz7Var.b.K(0);
            cz7Var.c = -1;
            cz7Var.e = false;
            if (j == 0) {
                ilbVar.d(!ilbVar.l);
                return;
            }
            if (ilbVar.h != 0) {
                long j3 = (ilbVar.i * j2) / 1000000;
                ilbVar.e = j3;
                ez7 ez7Var = ilbVar.d;
                String str = wkc.a;
                ez7Var.f0(j3);
                ilbVar.h = (byte) 2;
            }
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.a = oa4Var;
    }

    public final boolean g(md3 md3Var) {
        boolean z;
        dz7 dz7Var = new dz7();
        if (dz7Var.a(md3Var, true) && (dz7Var.a & 2) == 2) {
            int min = Math.min(dz7Var.e, 8);
            z58 z58Var = new z58(min);
            md3Var.d(z58Var.a, 0, min, false);
            z58Var.N(0);
            if (z58Var.a() >= 5 && z58Var.A() == 127 && z58Var.C() == 1179402563) {
                this.b = new nn4();
                return true;
            }
            z58Var.N(0);
            try {
                z = hcf.c(1, z58Var, true);
            } catch (c68 unused) {
                z = false;
            }
            if (z) {
                this.b = new exc();
            } else {
                z58Var.N(0);
                if (u18.e(z58Var, u18.o)) {
                    this.b = new u18();
                }
            }
            return true;
        }
        return false;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
