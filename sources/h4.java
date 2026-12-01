// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h4 implements l94 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final m28 b = new m28(TLObject.FLAG_14);
    public boolean c;

    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        m28 m28Var = this.b;
        int read = ((ic3) m94Var).read(m28Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        m28Var.N(0);
        m28Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(m28Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(m94 m94Var) {
        ic3 ic3Var;
        int i;
        m28 m28Var = new m28(10);
        int i2 = 0;
        while (true) {
            ic3Var = (ic3) m94Var;
            ic3Var.d(m28Var.a, 0, 10, false);
            m28Var.N(0);
            if (m28Var.D() != 4801587) {
                break;
            }
            m28Var.O(3);
            int z = m28Var.z();
            i2 += z + 10;
            ic3Var.a(z, false);
        }
        ic3Var.f = 0;
        ic3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ic3Var.d(m28Var.a, 0, 7, false);
            m28Var.N(0);
            int H = m28Var.H();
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
                byte[] bArr = m28Var.a;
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

    @Override // l94
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.a.h(n94Var, new nbc(0, 1));
        n94Var.B();
        n94Var.f0(new ad0(-9223372036854775807L));
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
