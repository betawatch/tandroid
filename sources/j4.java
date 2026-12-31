// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j4 implements w94 {
    public final i4 a = new i4(null, 0, "audio/ac4", (byte) 1);
    public final h48 b = new h48(TLObject.FLAG_14);
    public boolean c;

    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        h48 h48Var = this.b;
        int read = ((ec3) x94Var).read(h48Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        h48Var.N(0);
        h48Var.M(read);
        boolean z = this.c;
        i4 i4Var = this.a;
        if (!z) {
            i4Var.o = 0L;
            this.c = true;
        }
        i4Var.c(h48Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(x94 x94Var) {
        ec3 ec3Var;
        int i;
        h48 h48Var = new h48(10);
        int i2 = 0;
        while (true) {
            ec3Var = (ec3) x94Var;
            ec3Var.f(h48Var.a, 0, 10, false);
            h48Var.N(0);
            if (h48Var.D() != 4801587) {
                break;
            }
            h48Var.O(3);
            int z = h48Var.z();
            i2 += z + 10;
            ec3Var.a(z, false);
        }
        ec3Var.f = 0;
        ec3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ec3Var.f(h48Var.a, 0, 7, false);
            h48Var.N(0);
            int H = h48Var.H();
            if (H != 44096 && H != 44097) {
                ec3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                ec3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = h48Var.a;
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
                ec3Var.a(i - 7, false);
            }
        }
    }

    @Override // w94
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.a.h(y94Var, new mdf(0, 1));
        y94Var.O0();
        y94Var.S1(new ke0(-9223372036854775807L));
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
