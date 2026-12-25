// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h4 implements rf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final yd8 b = new yd8(TLObject.FLAG_14);
    public boolean c;

    @Override // rf4
    public final int b(sf4 sf4Var, u41 u41Var) {
        yd8 yd8Var = this.b;
        int read = ((vg3) sf4Var).read(yd8Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        yd8Var.N(0);
        yd8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(yd8Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var;
        int i;
        yd8 yd8Var = new yd8(10);
        int i2 = 0;
        while (true) {
            vg3Var = (vg3) sf4Var;
            vg3Var.h(yd8Var.a, 0, 10, false);
            yd8Var.N(0);
            if (yd8Var.D() != 4801587) {
                break;
            }
            yd8Var.O(3);
            int z = yd8Var.z();
            i2 += z + 10;
            vg3Var.a(z, false);
        }
        vg3Var.f = 0;
        vg3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            vg3Var.h(yd8Var.a, 0, 7, false);
            yd8Var.N(0);
            int H = yd8Var.H();
            if (H != 44096 && H != 44097) {
                vg3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                vg3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = yd8Var.a;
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
                vg3Var.a(i - 7, false);
            }
        }
    }

    @Override // rf4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.a.g(tf4Var, new iqc(0, 1));
        tf4Var.Z();
        tf4Var.z1(new kf0(-9223372036854775807L));
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
