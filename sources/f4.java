// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f4 implements lf4 {
    public final g4 a = new g4("audio/ac3");
    public final td8 b = new td8(2786);
    public boolean c;

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        td8 td8Var = this.b;
        int read = ((og3) mf4Var).read(td8Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        td8Var.N(0);
        td8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(td8Var);
        return 0;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        og3 og3Var;
        int a;
        td8 td8Var = new td8(10);
        int i = 0;
        while (true) {
            og3Var = (og3) mf4Var;
            og3Var.e(td8Var.a, 0, 10, false);
            td8Var.N(0);
            if (td8Var.D() != 4801587) {
                break;
            }
            td8Var.O(3);
            int z = td8Var.z();
            i += z + 10;
            og3Var.a(z, false);
        }
        og3Var.f = 0;
        og3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            og3Var.e(td8Var.a, 0, 6, false);
            td8Var.N(0);
            if (td8Var.H() != 2935) {
                og3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                og3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = td8Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = zj3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                og3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.a.g(nf4Var, new j9e(0, 1));
        nf4Var.S();
        nf4Var.E0(new if0(-9223372036854775807L));
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
