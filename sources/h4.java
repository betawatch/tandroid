// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h4 implements xb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final r88 b = new r88(TLObject.FLAG_14);
    public boolean c;

    @Override // xb4
    public final int b(yb4 yb4Var, p31 p31Var) {
        r88 r88Var = this.b;
        int read = ((td3) yb4Var).read(r88Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        r88Var.N(0);
        r88Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.e(r88Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(yb4 yb4Var) {
        td3 td3Var;
        int i;
        r88 r88Var = new r88(10);
        int i2 = 0;
        while (true) {
            td3Var = (td3) yb4Var;
            td3Var.i(r88Var.a, 0, 10, false);
            r88Var.N(0);
            if (r88Var.D() != 4801587) {
                break;
            }
            r88Var.O(3);
            int z = r88Var.z();
            i2 += z + 10;
            td3Var.a(z, false);
        }
        td3Var.f = 0;
        td3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            td3Var.i(r88Var.a, 0, 7, false);
            r88Var.N(0);
            int H = r88Var.H();
            if (H != 44096 && H != 44097) {
                td3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                td3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = r88Var.a;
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
                td3Var.a(i - 7, false);
            }
        }
    }

    @Override // xb4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.g();
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.a.k(zb4Var, new g5f(0, 1));
        zb4Var.z0();
        zb4Var.h1(new pe0(-9223372036854775807L));
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
