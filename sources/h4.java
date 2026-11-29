// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h4 implements h94 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final n08 b = new n08(TLObject.FLAG_14);
    public boolean c;

    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        n08 n08Var = this.b;
        int read = ((kc3) i94Var).read(n08Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        n08Var.N(0);
        n08Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(n08Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(i94 i94Var) {
        kc3 kc3Var;
        int i;
        n08 n08Var = new n08(10);
        int i2 = 0;
        while (true) {
            kc3Var = (kc3) i94Var;
            kc3Var.d(n08Var.a, 0, 10, false);
            n08Var.N(0);
            if (n08Var.D() != 4801587) {
                break;
            }
            n08Var.O(3);
            int z = n08Var.z();
            i2 += z + 10;
            kc3Var.a(z, false);
        }
        kc3Var.f = 0;
        kc3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            kc3Var.d(n08Var.a, 0, 7, false);
            n08Var.N(0);
            int H = n08Var.H();
            if (H != 44096 && H != 44097) {
                kc3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                kc3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = n08Var.a;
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
                kc3Var.a(i - 7, false);
            }
        }
    }

    @Override // h94
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.a.h(j94Var, new m9c(0, 1));
        j94Var.B();
        j94Var.m0(new qd0(-9223372036854775807L));
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
