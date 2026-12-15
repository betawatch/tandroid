// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f4 implements bb4 {
    public final g4 a = new g4("audio/ac3");
    public final s68 b = new s68(2786);
    public boolean c;

    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        s68 s68Var = this.b;
        int read = ((yd3) cb4Var).read(s68Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        s68Var.N(0);
        s68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(s68Var);
        return 0;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        yd3 yd3Var;
        int a;
        s68 s68Var = new s68(10);
        int i = 0;
        while (true) {
            yd3Var = (yd3) cb4Var;
            yd3Var.f(s68Var.a, 0, 10, false);
            s68Var.N(0);
            if (s68Var.D() != 4801587) {
                break;
            }
            s68Var.O(3);
            int z = s68Var.z();
            i += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            yd3Var.f(s68Var.a, 0, 6, false);
            s68Var.N(0);
            if (s68Var.H() != 2935) {
                yd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                yd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = s68Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = qg3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                yd3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.a.h(db4Var, new tgc(0, 1));
        db4Var.C();
        db4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
