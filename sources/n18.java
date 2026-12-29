// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n18 implements xb4 {
    public zb4 a;
    public umb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            td3 td3Var = (td3) yb4Var;
            if (!g(td3Var)) {
                throw u88.a("Failed to determine bitstream type", null);
            }
            td3Var.f = 0;
        }
        if (!this.c) {
            e0f Z0 = this.a.Z0(0, 1);
            this.a.z0();
            umb umbVar = this.b;
            umbVar.c = this.a;
            umbVar.b = Z0;
            umbVar.d(true);
            this.c = true;
        }
        umb umbVar2 = this.b;
        p18 p18Var = umbVar2.a;
        r88 r88Var = p18Var.b;
        umbVar2.b.getClass();
        String str = lbf.a;
        byte b2 = umbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((td3) yb4Var).h((int) umbVar2.f, false);
                umbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                rfe.a();
                return 0;
            }
            td3 td3Var2 = (td3) yb4Var;
            long i = umbVar2.d.i(td3Var2);
            if (i >= 0) {
                p31Var.a = i;
                return 1;
            }
            if (i < -1) {
                umbVar2.a(-(i + 2));
            }
            if (!umbVar2.l) {
                b9a U = umbVar2.d.U();
                U.getClass();
                umbVar2.c.h1(U);
                umbVar2.b.d(U.h());
                umbVar2.l = true;
            }
            if (umbVar2.k <= 0 && !p18Var.b(td3Var2)) {
                umbVar2.h = (byte) 3;
                return -1;
            }
            umbVar2.k = 0L;
            long b3 = umbVar2.b(r88Var);
            if (b3 >= 0) {
                long j = umbVar2.g;
                if (j + b3 >= umbVar2.e) {
                    umbVar2.b.e(r88Var.c, r88Var);
                    umbVar2.b.a((j * 1000000) / umbVar2.i, 1, r88Var.c, 0, null);
                    umbVar2.e = -1L;
                }
            }
            umbVar2.g += b3;
            return 0;
        }
        while (true) {
            td3 td3Var3 = (td3) yb4Var;
            if (!p18Var.b(td3Var3)) {
                umbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = td3Var3.d;
            long j3 = umbVar2.f;
            umbVar2.k = j2 - j3;
            if (umbVar2.c(r88Var, j3, umbVar2.j)) {
                umbVar2.f = ((td3) yb4Var).d;
            } else {
                et4 et4Var = (et4) umbVar2.j.b;
                umbVar2.i = et4Var.P;
                if (!umbVar2.m) {
                    umbVar2.b.g(et4Var);
                    umbVar2.m = true;
                }
                j01 j01Var = (j01) umbVar2.j.c;
                if (j01Var != null) {
                    umbVar2.d = j01Var;
                } else {
                    long j4 = ((td3) yb4Var).c;
                    if (j4 != -1) {
                        q18 q18Var = p18Var.a;
                        boolean z = (q18Var.a & 4) != 0;
                        long j5 = umbVar2.f;
                        long j6 = q18Var.d + q18Var.e;
                        long j7 = q18Var.b;
                        b = 2;
                        umbVar2.d = new ff3(umbVar2, j5, j4, j6, j7, z);
                        umbVar2.h = b;
                        bArr = r88Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        r88Var.L(r88Var.c, Arrays.copyOf(bArr, Math.max(65025, r88Var.c)));
                        return 0;
                    }
                    umbVar2.d = new wki((byte) 27);
                }
                b = 2;
                umbVar2.h = b;
                bArr = r88Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        try {
            return g((td3) yb4Var);
        } catch (u88 unused) {
            return false;
        }
    }

    @Override // xb4
    public final void d(long j, long j2) {
        umb umbVar = this.b;
        if (umbVar != null) {
            p18 p18Var = umbVar.a;
            q18 q18Var = p18Var.a;
            q18Var.a = (short) 0;
            q18Var.b = 0L;
            q18Var.c = (short) 0;
            q18Var.d = 0;
            q18Var.e = 0;
            p18Var.b.K(0);
            p18Var.c = -1;
            p18Var.e = false;
            if (j == 0) {
                umbVar.d(!umbVar.l);
                return;
            }
            if (umbVar.h != 0) {
                long j3 = (umbVar.i * j2) / 1000000;
                umbVar.e = j3;
                r18 r18Var = umbVar.d;
                String str = lbf.a;
                r18Var.M0(j3);
                umbVar.h = (byte) 2;
            }
        }
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.a = zb4Var;
    }

    public final boolean g(td3 td3Var) {
        boolean z;
        q18 q18Var = new q18();
        if (q18Var.a(td3Var, true) && (q18Var.a & 2) == 2) {
            int min = Math.min(q18Var.e, 8);
            r88 r88Var = new r88(min);
            td3Var.i(r88Var.a, 0, min, false);
            r88Var.N(0);
            if (r88Var.a() >= 5 && r88Var.A() == 127 && r88Var.C() == 1179402563) {
                this.b = new yo4();
                return true;
            }
            r88Var.N(0);
            try {
                z = b6i.c(1, r88Var, true);
            } catch (u88 unused) {
                z = false;
            }
            if (z) {
                this.b = new jpf();
            } else {
                r88Var.N(0);
                if (o48.e(r88Var, o48.o)) {
                    this.b = new o48();
                }
            }
            return true;
        }
        return false;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
