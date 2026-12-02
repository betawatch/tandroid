// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class f4 implements k94 {
    public final g4 a = new g4("audio/ac3");
    public final n28 b = new n28(2786);
    public boolean c;

    @Override // k94
    public final int b(l94 l94Var, h21 h21Var) {
        n28 n28Var = this.b;
        int read = ((ic3) l94Var).read(n28Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        n28Var.N(0);
        n28Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(n28Var);
        return 0;
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        ic3 ic3Var;
        int a;
        n28 n28Var = new n28(10);
        int i = 0;
        while (true) {
            ic3Var = (ic3) l94Var;
            ic3Var.d(n28Var.a, 0, 10, false);
            n28Var.N(0);
            if (n28Var.D() != 4801587) {
                break;
            }
            n28Var.O(3);
            int z = n28Var.z();
            i += z + 10;
            ic3Var.a(z, false);
        }
        ic3Var.f = 0;
        ic3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ic3Var.d(n28Var.a, 0, 6, false);
            n28Var.N(0);
            if (n28Var.H() != 2935) {
                ic3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                ic3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = n28Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = bf3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                ic3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override // k94
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.a.h(m94Var, new qbc(0, 1));
        m94Var.B();
        m94Var.f0(new ad0(-9223372036854775807L));
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
