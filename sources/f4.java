// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f4 implements za4 {
    public final g4 a = new g4("audio/ac3");
    public final m88 b = new m88(2786);
    public boolean c;

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        m88 m88Var = this.b;
        int read = ((sd3) ab4Var).read(m88Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        m88Var.N(0);
        m88Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(m88Var);
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        sd3 sd3Var;
        int a;
        m88 m88Var = new m88(10);
        int i = 0;
        while (true) {
            sd3Var = (sd3) ab4Var;
            sd3Var.d(m88Var.a, 0, 10, false);
            m88Var.N(0);
            if (m88Var.D() != 4801587) {
                break;
            }
            m88Var.O(3);
            int z = m88Var.z();
            i += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            sd3Var.d(m88Var.a, 0, 6, false);
            m88Var.N(0);
            if (m88Var.H() != 2935) {
                sd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                sd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = m88Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = ng3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                sd3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a.h(bb4Var, new ljc(0, 1));
        bb4Var.j0();
        bb4Var.u0(new zd0(-9223372036854775807L));
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
