// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class h4 implements za4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final p68 b = new p68(TLObject.FLAG_14);
    public boolean c;

    @Override // za4
    public final int b(ab4 ab4Var, e31 e31Var) {
        p68 p68Var = this.b;
        int read = ((yd3) ab4Var).read(p68Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        p68Var.N(0);
        p68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(p68Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ab4 ab4Var) {
        yd3 yd3Var;
        int i;
        p68 p68Var = new p68(10);
        int i2 = 0;
        while (true) {
            yd3Var = (yd3) ab4Var;
            yd3Var.f(p68Var.a, 0, 10, false);
            p68Var.N(0);
            if (p68Var.D() != 4801587) {
                break;
            }
            p68Var.O(3);
            int z = p68Var.z();
            i2 += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            yd3Var.f(p68Var.a, 0, 7, false);
            p68Var.N(0);
            int H = p68Var.H();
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
                byte[] bArr = p68Var.a;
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

    @Override // za4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a.h(bb4Var, new mgc(0, 1));
        bb4Var.C();
        bb4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
