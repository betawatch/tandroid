// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h4 implements ia4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final r48 b = new r48(TLObject.FLAG_14);
    public boolean c;

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        r48 r48Var = this.b;
        int read = ((hd3) ja4Var).read(r48Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        r48Var.N(0);
        r48Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(r48Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var;
        int i;
        r48 r48Var = new r48(10);
        int i2 = 0;
        while (true) {
            hd3Var = (hd3) ja4Var;
            hd3Var.d(r48Var.a, 0, 10, false);
            r48Var.N(0);
            if (r48Var.D() != 4801587) {
                break;
            }
            r48Var.O(3);
            int z = r48Var.z();
            i2 += z + 10;
            hd3Var.a(z, false);
        }
        hd3Var.f = 0;
        hd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            hd3Var.d(r48Var.a, 0, 7, false);
            r48Var.N(0);
            int H = r48Var.H();
            if (H != 44096 && H != 44097) {
                hd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                hd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = r48Var.a;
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
                hd3Var.a(i - 7, false);
            }
        }
    }

    @Override // ia4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.a.h(ka4Var, new eec(0, 1));
        ka4Var.B();
        ka4Var.l0(new td0(-9223372036854775807L));
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
