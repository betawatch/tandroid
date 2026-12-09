// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class h4 implements ma4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final z58 b = new z58(TLObject.FLAG_14);
    public boolean c;

    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        z58 z58Var = this.b;
        int read = ((md3) na4Var).read(z58Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        z58Var.N(0);
        z58Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(z58Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(na4 na4Var) {
        md3 md3Var;
        int i;
        z58 z58Var = new z58(10);
        int i2 = 0;
        while (true) {
            md3Var = (md3) na4Var;
            md3Var.d(z58Var.a, 0, 10, false);
            z58Var.N(0);
            if (z58Var.D() != 4801587) {
                break;
            }
            z58Var.O(3);
            int z = z58Var.z();
            i2 += z + 10;
            md3Var.a(z, false);
        }
        md3Var.f = 0;
        md3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            md3Var.d(z58Var.a, 0, 7, false);
            z58Var.N(0);
            int H = z58Var.H();
            if (H != 44096 && H != 44097) {
                md3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                md3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = z58Var.a;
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
                md3Var.a(i - 7, false);
            }
        }
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.a.h(oa4Var, new yec(0, 1));
        oa4Var.A();
        oa4Var.x0(new yd0(-9223372036854775807L));
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
