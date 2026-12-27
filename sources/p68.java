// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p68 implements lf4 {
    public nf4 a;
    public pvb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            og3 og3Var = (og3) mf4Var;
            if (!g(og3Var)) {
                throw wd8.a("Failed to determine bitstream type", null);
            }
            og3Var.f = 0;
        }
        if (!this.c) {
            m4e D0 = this.a.D0(0, 1);
            this.a.S();
            pvb pvbVar = this.b;
            pvbVar.c = this.a;
            pvbVar.b = D0;
            pvbVar.d(true);
            this.c = true;
        }
        pvb pvbVar2 = this.b;
        r68 r68Var = pvbVar2.a;
        td8 td8Var = r68Var.b;
        pvbVar2.b.getClass();
        String str = ufe.a;
        byte b2 = pvbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((og3) mf4Var).j((int) pvbVar2.f, false);
                pvbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                ujd.a();
                return 0;
            }
            og3 og3Var2 = (og3) mf4Var;
            long s = pvbVar2.d.s(og3Var2);
            if (s >= 0) {
                p41Var.a = s;
                return 1;
            }
            if (s < -1) {
                pvbVar2.a(-(s + 2));
            }
            if (!pvbVar2.l) {
                bga I = pvbVar2.d.I();
                I.getClass();
                pvbVar2.c.E0(I);
                pvbVar2.b.d(I.h());
                pvbVar2.l = true;
            }
            if (pvbVar2.k <= 0 && !r68Var.b(og3Var2)) {
                pvbVar2.h = (byte) 3;
                return -1;
            }
            pvbVar2.k = 0L;
            long b3 = pvbVar2.b(td8Var);
            if (b3 >= 0) {
                long j = pvbVar2.g;
                if (j + b3 >= pvbVar2.e) {
                    pvbVar2.b.e(td8Var.c, td8Var);
                    pvbVar2.b.a((j * 1000000) / pvbVar2.i, 1, td8Var.c, 0, null);
                    pvbVar2.e = -1L;
                }
            }
            pvbVar2.g += b3;
            return 0;
        }
        while (true) {
            og3 og3Var3 = (og3) mf4Var;
            if (!r68Var.b(og3Var3)) {
                pvbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = og3Var3.d;
            long j3 = pvbVar2.f;
            pvbVar2.k = j2 - j3;
            if (pvbVar2.c(td8Var, j3, pvbVar2.j)) {
                pvbVar2.f = ((og3) mf4Var).d;
            } else {
                bx4 bx4Var = (bx4) pvbVar2.j.b;
                pvbVar2.i = bx4Var.P;
                if (!pvbVar2.m) {
                    pvbVar2.b.g(bx4Var);
                    pvbVar2.m = true;
                }
                k11 k11Var = (k11) pvbVar2.j.c;
                if (k11Var != null) {
                    pvbVar2.d = k11Var;
                } else {
                    long j4 = ((og3) mf4Var).c;
                    if (j4 != -1) {
                        s68 s68Var = r68Var.a;
                        boolean z = (s68Var.a & 4) != 0;
                        long j5 = pvbVar2.f;
                        long j6 = s68Var.d + s68Var.e;
                        long j7 = s68Var.b;
                        b = 2;
                        pvbVar2.d = new xh3(pvbVar2, j5, j4, j6, j7, z);
                        pvbVar2.h = b;
                        bArr = td8Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        td8Var.L(td8Var.c, Arrays.copyOf(bArr, Math.max(65025, td8Var.c)));
                        return 0;
                    }
                    pvbVar2.d = new nch((byte) 27);
                }
                b = 2;
                pvbVar2.h = b;
                bArr = td8Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        try {
            return g((og3) mf4Var);
        } catch (wd8 unused) {
            return false;
        }
    }

    @Override // lf4
    public final void d(long j, long j2) {
        pvb pvbVar = this.b;
        if (pvbVar != null) {
            r68 r68Var = pvbVar.a;
            s68 s68Var = r68Var.a;
            s68Var.a = (short) 0;
            s68Var.b = 0L;
            s68Var.c = (short) 0;
            s68Var.d = 0;
            s68Var.e = 0;
            r68Var.b.K(0);
            r68Var.c = -1;
            r68Var.e = false;
            if (j == 0) {
                pvbVar.d(!pvbVar.l);
                return;
            }
            if (pvbVar.h != 0) {
                long j3 = (pvbVar.i * j2) / 1000000;
                pvbVar.e = j3;
                t68 t68Var = pvbVar.d;
                String str = ufe.a;
                t68Var.Z0(j3);
                pvbVar.h = (byte) 2;
            }
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.a = nf4Var;
    }

    public final boolean g(og3 og3Var) {
        boolean z;
        s68 s68Var = new s68();
        if (s68Var.a(og3Var, true) && (s68Var.a & 2) == 2) {
            int min = Math.min(s68Var.e, 8);
            td8 td8Var = new td8(min);
            og3Var.e(td8Var.a, 0, min, false);
            td8Var.N(0);
            if (td8Var.a() >= 5 && td8Var.A() == 127 && td8Var.C() == 1179402563) {
                this.b = new ss4();
                return true;
            }
            td8Var.N(0);
            try {
                z = r9h.c(1, td8Var, true);
            } catch (wd8 unused) {
                z = false;
            }
            if (z) {
                this.b = new pte();
            } else {
                td8Var.N(0);
                if (q98.e(td8Var, q98.o)) {
                    this.b = new q98();
                }
            }
            return true;
        }
        return false;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
