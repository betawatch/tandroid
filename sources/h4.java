// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h4 implements tf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final ye8 b = new ye8(TLObject.FLAG_14);
    public boolean c;

    @Override // tf4
    public final int b(uf4 uf4Var, w41 w41Var) {
        ye8 ye8Var = this.b;
        int read = ((xg3) uf4Var).read(ye8Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        ye8Var.N(0);
        ye8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(ye8Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var;
        int i;
        ye8 ye8Var = new ye8(10);
        int i2 = 0;
        while (true) {
            xg3Var = (xg3) uf4Var;
            xg3Var.h(ye8Var.a, 0, 10, false);
            ye8Var.N(0);
            if (ye8Var.D() != 4801587) {
                break;
            }
            ye8Var.O(3);
            int z = ye8Var.z();
            i2 += z + 10;
            xg3Var.a(z, false);
        }
        xg3Var.f = 0;
        xg3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            xg3Var.h(ye8Var.a, 0, 7, false);
            ye8Var.N(0);
            int H = ye8Var.H();
            if (H != 44096 && H != 44097) {
                xg3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                xg3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = ye8Var.a;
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
                xg3Var.a(i - 7, false);
            }
        }
    }

    @Override // tf4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.a.g(vf4Var, new rrc(0, 1));
        vf4Var.a0();
        vf4Var.A1(new kf0(-9223372036854775807L));
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
