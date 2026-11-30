// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f4 implements p84 {
    public final g4 a = new g4("audio/ac3");
    public final i18 b = new i18(2786);
    public boolean c;

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        i18 i18Var = this.b;
        int read = ((ob3) q84Var).read(i18Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        i18Var.N(0);
        i18Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(i18Var);
        return 0;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        ob3 ob3Var;
        int a;
        i18 i18Var = new i18(10);
        int i = 0;
        while (true) {
            ob3Var = (ob3) q84Var;
            ob3Var.d(i18Var.a, 0, 10, false);
            i18Var.N(0);
            if (i18Var.D() != 4801587) {
                break;
            }
            i18Var.O(3);
            int z = i18Var.z();
            i += z + 10;
            ob3Var.a(z, false);
        }
        ob3Var.f = 0;
        ob3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ob3Var.d(i18Var.a, 0, 6, false);
            i18Var.N(0);
            if (i18Var.H() != 2935) {
                ob3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                ob3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = i18Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = ge3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                ob3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.a.h(r84Var, new iac(0, 1));
        r84Var.C();
        r84Var.m0(new qc0(-9223372036854775807L));
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
