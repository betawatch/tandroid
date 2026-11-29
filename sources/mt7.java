// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mt7 implements h94 {
    public j94 a;
    public vfb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            kc3 kc3Var = (kc3) i94Var;
            if (!g(kc3Var)) {
                throw q08.a("Failed to determine bitstream type", null);
            }
            kc3Var.f = 0;
        }
        if (!this.c) {
            y4c e0 = this.a.e0(0, 1);
            this.a.B();
            vfb vfbVar = this.b;
            vfbVar.c = this.a;
            vfbVar.b = e0;
            vfbVar.d(true);
            this.c = true;
        }
        vfb vfbVar2 = this.b;
        ot7 ot7Var = vfbVar2.a;
        n08 n08Var = ot7Var.b;
        vfbVar2.b.getClass();
        String str = ifc.a;
        byte b2 = vfbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((kc3) i94Var).m((int) vfbVar2.f, false);
                vfbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                okb.c();
                return 0;
            }
            kc3 kc3Var2 = (kc3) i94Var;
            long p = vfbVar2.d.p(kc3Var2);
            if (p >= 0) {
                v21Var.a = p;
                return 1;
            }
            if (p < -1) {
                vfbVar2.a(-(p + 2));
            }
            if (!vfbVar2.l) {
                s1a D = vfbVar2.d.D();
                D.getClass();
                vfbVar2.c.m0(D);
                vfbVar2.b.d(D.h());
                vfbVar2.l = true;
            }
            if (vfbVar2.k <= 0 && !ot7Var.b(kc3Var2)) {
                vfbVar2.h = (byte) 3;
                return -1;
            }
            vfbVar2.k = 0L;
            long b3 = vfbVar2.b(n08Var);
            if (b3 >= 0) {
                long j = vfbVar2.g;
                if (j + b3 >= vfbVar2.e) {
                    vfbVar2.b.e(n08Var.c, n08Var);
                    vfbVar2.b.a((j * 1000000) / vfbVar2.i, 1, n08Var.c, 0, null);
                    vfbVar2.e = -1L;
                }
            }
            vfbVar2.g += b3;
            return 0;
        }
        while (true) {
            kc3 kc3Var3 = (kc3) i94Var;
            if (!ot7Var.b(kc3Var3)) {
                vfbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = kc3Var3.d;
            long j3 = vfbVar2.f;
            vfbVar2.k = j2 - j3;
            if (vfbVar2.c(n08Var, j3, vfbVar2.j)) {
                vfbVar2.f = ((kc3) i94Var).d;
            } else {
                np4 np4Var = (np4) vfbVar2.j.b;
                vfbVar2.i = np4Var.P;
                if (!vfbVar2.m) {
                    vfbVar2.b.g(np4Var);
                    vfbVar2.m = true;
                }
                tz0 tz0Var = (tz0) vfbVar2.j.c;
                if (tz0Var != null) {
                    vfbVar2.d = tz0Var;
                } else {
                    long j4 = ((kc3) i94Var).c;
                    if (j4 != -1) {
                        pt7 pt7Var = ot7Var.a;
                        boolean z = (pt7Var.a & 4) != 0;
                        long j5 = vfbVar2.f;
                        long j6 = pt7Var.d + pt7Var.e;
                        long j7 = pt7Var.b;
                        b = 2;
                        vfbVar2.d = new td3(vfbVar2, j5, j4, j6, j7, z);
                        vfbVar2.h = b;
                        bArr = n08Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        n08Var.L(n08Var.c, Arrays.copyOf(bArr, Math.max(65025, n08Var.c)));
                        return 0;
                    }
                    vfbVar2.d = new odf((byte) 26);
                }
                b = 2;
                vfbVar2.h = b;
                bArr = n08Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        try {
            return g((kc3) i94Var);
        } catch (q08 unused) {
            return false;
        }
    }

    @Override // h94
    public final void d(long j, long j2) {
        vfb vfbVar = this.b;
        if (vfbVar != null) {
            ot7 ot7Var = vfbVar.a;
            pt7 pt7Var = ot7Var.a;
            pt7Var.a = (short) 0;
            pt7Var.b = 0L;
            pt7Var.c = (short) 0;
            pt7Var.d = 0;
            pt7Var.e = 0;
            ot7Var.b.K(0);
            ot7Var.c = -1;
            ot7Var.e = false;
            if (j == 0) {
                vfbVar.d(!vfbVar.l);
                return;
            }
            if (vfbVar.h != 0) {
                long j3 = (vfbVar.i * j2) / 1000000;
                vfbVar.e = j3;
                qt7 qt7Var = vfbVar.d;
                String str = ifc.a;
                qt7Var.p0(j3);
                vfbVar.h = (byte) 2;
            }
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.a = j94Var;
    }

    public final boolean g(kc3 kc3Var) {
        boolean z;
        pt7 pt7Var = new pt7();
        if (pt7Var.a(kc3Var, true) && (pt7Var.a & 2) == 2) {
            int min = Math.min(pt7Var.e, 8);
            n08 n08Var = new n08(min);
            kc3Var.d(n08Var.a, 0, min, false);
            n08Var.N(0);
            if (n08Var.a() >= 5 && n08Var.A() == 127 && n08Var.C() == 1179402563) {
                this.b = new jl4();
                return true;
            }
            n08Var.N(0);
            try {
                z = d6f.c(1, n08Var, true);
            } catch (q08 unused) {
                z = false;
            }
            if (z) {
                this.b = new orc();
            } else {
                n08Var.N(0);
                if (hw7.e(n08Var, hw7.o)) {
                    this.b = new hw7();
                }
            }
            return true;
        }
        return false;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
