// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h4 implements n84 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final b08 b = new b08(TLObject.FLAG_14);
    public boolean c;

    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        b08 b08Var = this.b;
        int read = ((lb3) o84Var).read(b08Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        b08Var.N(0);
        b08Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(b08Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(o84 o84Var) {
        lb3 lb3Var;
        int i;
        b08 b08Var = new b08(10);
        int i2 = 0;
        while (true) {
            lb3Var = (lb3) o84Var;
            lb3Var.d(b08Var.a, 0, 10, false);
            b08Var.N(0);
            if (b08Var.D() != 4801587) {
                break;
            }
            b08Var.O(3);
            int z = b08Var.z();
            i2 += z + 10;
            lb3Var.a(z, false);
        }
        lb3Var.f = 0;
        lb3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            lb3Var.d(b08Var.a, 0, 7, false);
            b08Var.N(0);
            int H = b08Var.H();
            if (H != 44096 && H != 44097) {
                lb3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                lb3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = b08Var.a;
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
                lb3Var.a(i - 7, false);
            }
        }
    }

    @Override // n84
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.a.h(p84Var, new b9c(0, 1));
        p84Var.D();
        p84Var.m0(new qc0(-9223372036854775807L));
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
