// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class f18 implements za4 {
    public bb4 a;
    public apb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            sd3 sd3Var = (sd3) ab4Var;
            if (!g(sd3Var)) {
                throw p88.a("Failed to determine bitstream type", null);
            }
            sd3Var.f = 0;
        }
        if (!this.c) {
            wec r0 = this.a.r0(0, 1);
            this.a.j0();
            apb apbVar = this.b;
            apbVar.c = this.a;
            apbVar.b = r0;
            apbVar.d(true);
            this.c = true;
        }
        apb apbVar2 = this.b;
        h18 h18Var = apbVar2.a;
        m88 m88Var = h18Var.b;
        apbVar2.b.getClass();
        String str = spc.a;
        byte b2 = apbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((sd3) ab4Var).m((int) apbVar2.f, false);
                apbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                cub.a();
                return 0;
            }
            sd3 sd3Var2 = (sd3) ab4Var;
            long g = apbVar2.d.g(sd3Var2);
            if (g >= 0) {
                b31Var.a = g;
                return 1;
            }
            if (g < -1) {
                apbVar2.a(-(g + 2));
            }
            if (!apbVar2.l) {
                v9a x = apbVar2.d.x();
                x.getClass();
                apbVar2.c.u0(x);
                apbVar2.b.d(x.h());
                apbVar2.l = true;
            }
            if (apbVar2.k <= 0 && !h18Var.b(sd3Var2)) {
                apbVar2.h = (byte) 3;
                return -1;
            }
            apbVar2.k = 0L;
            long b3 = apbVar2.b(m88Var);
            if (b3 >= 0) {
                long j = apbVar2.g;
                if (j + b3 >= apbVar2.e) {
                    apbVar2.b.e(m88Var.c, m88Var);
                    apbVar2.b.a((j * 1000000) / apbVar2.i, 1, m88Var.c, 0, null);
                    apbVar2.e = -1L;
                }
            }
            apbVar2.g += b3;
            return 0;
        }
        while (true) {
            sd3 sd3Var3 = (sd3) ab4Var;
            if (!h18Var.b(sd3Var3)) {
                apbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = sd3Var3.d;
            long j3 = apbVar2.f;
            apbVar2.k = j2 - j3;
            if (apbVar2.c(m88Var, j3, apbVar2.j)) {
                apbVar2.f = ((sd3) ab4Var).d;
            } else {
                is4 is4Var = (is4) apbVar2.j.b;
                apbVar2.i = is4Var.P;
                if (!apbVar2.m) {
                    apbVar2.b.g(is4Var);
                    apbVar2.m = true;
                }
                yz0 yz0Var = (yz0) apbVar2.j.c;
                if (yz0Var != null) {
                    apbVar2.d = yz0Var;
                } else {
                    long j4 = ((sd3) ab4Var).c;
                    if (j4 != -1) {
                        i18 i18Var = h18Var.a;
                        boolean z = (i18Var.a & 4) != 0;
                        long j5 = apbVar2.f;
                        long j6 = i18Var.d + i18Var.e;
                        long j7 = i18Var.b;
                        b = 2;
                        apbVar2.d = new df3(apbVar2, j5, j4, j6, j7, z);
                        apbVar2.h = b;
                        bArr = m88Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        m88Var.L(m88Var.c, Arrays.copyOf(bArr, Math.max(65025, m88Var.c)));
                        return 0;
                    }
                    apbVar2.d = new qof((byte) 26);
                }
                b = 2;
                apbVar2.h = b;
                bArr = m88Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        try {
            return g((sd3) ab4Var);
        } catch (p88 unused) {
            return false;
        }
    }

    @Override // za4
    public final void d(long j, long j2) {
        apb apbVar = this.b;
        if (apbVar != null) {
            h18 h18Var = apbVar.a;
            i18 i18Var = h18Var.a;
            i18Var.a = (short) 0;
            i18Var.b = 0L;
            i18Var.c = (short) 0;
            i18Var.d = 0;
            i18Var.e = 0;
            h18Var.b.K(0);
            h18Var.c = -1;
            h18Var.e = false;
            if (j == 0) {
                apbVar.d(!apbVar.l);
                return;
            }
            if (apbVar.h != 0) {
                long j3 = (apbVar.i * j2) / 1000000;
                apbVar.e = j3;
                j18 j18Var = apbVar.d;
                String str = spc.a;
                j18Var.S(j3);
                apbVar.h = (byte) 2;
            }
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
    }

    public final boolean g(sd3 sd3Var) {
        boolean z;
        i18 i18Var = new i18();
        if (i18Var.a(sd3Var, true) && (i18Var.a & 2) == 2) {
            int min = Math.min(i18Var.e, 8);
            m88 m88Var = new m88(min);
            sd3Var.d(m88Var.a, 0, min, false);
            m88Var.N(0);
            if (m88Var.a() >= 5 && m88Var.A() == 127 && m88Var.C() == 1179402563) {
                this.b = new ao4();
                return true;
            }
            m88Var.N(0);
            try {
                z = mhf.c(1, m88Var, true);
            } catch (p88 unused) {
                z = false;
            }
            if (z) {
                this.b = new i2d();
            } else {
                m88Var.N(0);
                if (f48.e(m88Var, f48.o)) {
                    this.b = new f48();
                }
            }
            return true;
        }
        return false;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
