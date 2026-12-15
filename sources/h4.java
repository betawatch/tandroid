// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h4 implements bb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final s68 b = new s68(TLObject.FLAG_14);
    public boolean c;

    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        s68 s68Var = this.b;
        int read = ((yd3) cb4Var).read(s68Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        s68Var.N(0);
        s68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(s68Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(cb4 cb4Var) {
        yd3 yd3Var;
        int i;
        s68 s68Var = new s68(10);
        int i2 = 0;
        while (true) {
            yd3Var = (yd3) cb4Var;
            yd3Var.f(s68Var.a, 0, 10, false);
            s68Var.N(0);
            if (s68Var.D() != 4801587) {
                break;
            }
            s68Var.O(3);
            int z = s68Var.z();
            i2 += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            yd3Var.f(s68Var.a, 0, 7, false);
            s68Var.N(0);
            int H = s68Var.H();
            if (H != 44096 && H != 44097) {
                yd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                yd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = s68Var.a;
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
                yd3Var.a(i - 7, false);
            }
        }
    }

    @Override // bb4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.a.h(db4Var, new tgc(0, 1));
        db4Var.C();
        db4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
