// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class h4 implements ea4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final l48 b = new l48(TLObject.FLAG_14);
    public boolean c;

    @Override // ea4
    public final int b(fa4 fa4Var, u21 u21Var) {
        l48 l48Var = this.b;
        int read = ((bd3) fa4Var).read(l48Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        l48Var.N(0);
        l48Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(l48Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var;
        int i;
        l48 l48Var = new l48(10);
        int i2 = 0;
        while (true) {
            bd3Var = (bd3) fa4Var;
            bd3Var.d(l48Var.a, 0, 10, false);
            l48Var.N(0);
            if (l48Var.D() != 4801587) {
                break;
            }
            l48Var.O(3);
            int z = l48Var.z();
            i2 += z + 10;
            bd3Var.a(z, false);
        }
        bd3Var.f = 0;
        bd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            bd3Var.d(l48Var.a, 0, 7, false);
            l48Var.N(0);
            int H = l48Var.H();
            if (H != 44096 && H != 44097) {
                bd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                bd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = l48Var.a;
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
                bd3Var.a(i - 7, false);
            }
        }
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.a.h(ga4Var, new ydc(0, 1));
        ga4Var.B();
        ga4Var.m0(new od0(-9223372036854775807L));
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
