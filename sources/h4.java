// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class h4 implements fa4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final d38 b = new d38(TLObject.FLAG_14);
    public boolean c;

    @Override // fa4
    public final int b(ga4 ga4Var, u21 u21Var) {
        d38 d38Var = this.b;
        int read = ((cd3) ga4Var).read(d38Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        d38Var.N(0);
        d38Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(d38Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ga4 ga4Var) {
        cd3 cd3Var;
        int i;
        d38 d38Var = new d38(10);
        int i2 = 0;
        while (true) {
            cd3Var = (cd3) ga4Var;
            cd3Var.d(d38Var.a, 0, 10, false);
            d38Var.N(0);
            if (d38Var.D() != 4801587) {
                break;
            }
            d38Var.O(3);
            int z = d38Var.z();
            i2 += z + 10;
            cd3Var.a(z, false);
        }
        cd3Var.f = 0;
        cd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            cd3Var.d(d38Var.a, 0, 7, false);
            d38Var.N(0);
            int H = d38Var.H();
            if (H != 44096 && H != 44097) {
                cd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                cd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = d38Var.a;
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
                cd3Var.a(i - 7, false);
            }
        }
    }

    @Override // fa4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.a.h(ha4Var, new jcc(0, 1));
        ha4Var.B();
        ha4Var.m0(new od0(-9223372036854775807L));
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
