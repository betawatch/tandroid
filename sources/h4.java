// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class h4 implements k94 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final n28 b = new n28(TLObject.FLAG_14);
    public boolean c;

    @Override // k94
    public final int b(l94 l94Var, h21 h21Var) {
        n28 n28Var = this.b;
        int read = ((ic3) l94Var).read(n28Var.a, 0, TLObject.FLAG_14);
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

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(l94 l94Var) {
        ic3 ic3Var;
        int i;
        n28 n28Var = new n28(10);
        int i2 = 0;
        while (true) {
            ic3Var = (ic3) l94Var;
            ic3Var.d(n28Var.a, 0, 10, false);
            n28Var.N(0);
            if (n28Var.D() != 4801587) {
                break;
            }
            n28Var.O(3);
            int z = n28Var.z();
            i2 += z + 10;
            ic3Var.a(z, false);
        }
        ic3Var.f = 0;
        ic3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ic3Var.d(n28Var.a, 0, 7, false);
            n28Var.N(0);
            int H = n28Var.H();
            if (H != 44096 && H != 44097) {
                ic3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                ic3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = n28Var.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (H == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    break;
                }
                ic3Var.a(i - 7, false);
            }
        }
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
