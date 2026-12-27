// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h4 implements mf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final te8 b = new te8(TLObject.FLAG_14);
    public boolean c;

    @Override // mf4
    public final int b(nf4 nf4Var, q41 q41Var) {
        te8 te8Var = this.b;
        int read = ((pg3) nf4Var).read(te8Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        te8Var.N(0);
        te8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(te8Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var;
        int i;
        te8 te8Var = new te8(10);
        int i2 = 0;
        while (true) {
            pg3Var = (pg3) nf4Var;
            pg3Var.e(te8Var.a, 0, 10, false);
            te8Var.N(0);
            if (te8Var.D() != 4801587) {
                break;
            }
            te8Var.O(3);
            int z = te8Var.z();
            i2 += z + 10;
            pg3Var.a(z, false);
        }
        pg3Var.f = 0;
        pg3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            pg3Var.e(te8Var.a, 0, 7, false);
            te8Var.N(0);
            int H = te8Var.H();
            if (H != 44096 && H != 44097) {
                pg3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                pg3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = te8Var.a;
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
                pg3Var.a(i - 7, false);
            }
        }
    }

    @Override // mf4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.a.g(of4Var, new vae(0, 1));
        of4Var.S();
        of4Var.F0(new if0(-9223372036854775807L));
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
