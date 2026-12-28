// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h4 implements wb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final z68 b = new z68(TLObject.FLAG_14);
    public boolean c;

    @Override // wb4
    public final int b(xb4 xb4Var, o31 o31Var) {
        z68 z68Var = this.b;
        int read = ((sd3) xb4Var).read(z68Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        z68Var.N(0);
        z68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.e(z68Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var;
        int i;
        z68 z68Var = new z68(10);
        int i2 = 0;
        while (true) {
            sd3Var = (sd3) xb4Var;
            sd3Var.i(z68Var.a, 0, 10, false);
            z68Var.N(0);
            if (z68Var.D() != 4801587) {
                break;
            }
            z68Var.O(3);
            int z = z68Var.z();
            i2 += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            sd3Var.i(z68Var.a, 0, 7, false);
            z68Var.N(0);
            int H = z68Var.H();
            if (H != 44096 && H != 44097) {
                sd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                sd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = z68Var.a;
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
                sd3Var.a(i - 7, false);
            }
        }
    }

    @Override // wb4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.g();
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.a.k(yb4Var, new o1f(0, 1));
        yb4Var.n0();
        yb4Var.Z0(new pe0(-9223372036854775807L));
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
