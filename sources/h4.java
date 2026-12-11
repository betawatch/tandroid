// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class h4 implements la4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final o58 b = new o58(TLObject.FLAG_14);
    public boolean c;

    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        o58 o58Var = this.b;
        int read = ((kd3) ma4Var).read(o58Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        o58Var.N(0);
        o58Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(o58Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var;
        int i;
        o58 o58Var = new o58(10);
        int i2 = 0;
        while (true) {
            kd3Var = (kd3) ma4Var;
            kd3Var.d(o58Var.a, 0, 10, false);
            o58Var.N(0);
            if (o58Var.D() != 4801587) {
                break;
            }
            o58Var.O(3);
            int z = o58Var.z();
            i2 += z + 10;
            kd3Var.a(z, false);
        }
        kd3Var.f = 0;
        kd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            kd3Var.d(o58Var.a, 0, 7, false);
            o58Var.N(0);
            int H = o58Var.H();
            if (H != 44096 && H != 44097) {
                kd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                kd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = o58Var.a;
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
                kd3Var.a(i - 7, false);
            }
        }
    }

    @Override // la4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.a.h(na4Var, new tec(0, 1));
        na4Var.B();
        na4Var.Q0(new yd0(-9223372036854775807L));
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
