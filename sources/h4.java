// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h4 implements p84 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final i18 b = new i18(TLObject.FLAG_14);
    public boolean c;

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        i18 i18Var = this.b;
        int read = ((ob3) q84Var).read(i18Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        i18Var.N(0);
        i18Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(i18Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(q84 q84Var) {
        ob3 ob3Var;
        int i;
        i18 i18Var = new i18(10);
        int i2 = 0;
        while (true) {
            ob3Var = (ob3) q84Var;
            ob3Var.d(i18Var.a, 0, 10, false);
            i18Var.N(0);
            if (i18Var.D() != 4801587) {
                break;
            }
            i18Var.O(3);
            int z = i18Var.z();
            i2 += z + 10;
            ob3Var.a(z, false);
        }
        ob3Var.f = 0;
        ob3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ob3Var.d(i18Var.a, 0, 7, false);
            i18Var.N(0);
            int H = i18Var.H();
            if (H != 44096 && H != 44097) {
                ob3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                ob3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = i18Var.a;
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
                ob3Var.a(i - 7, false);
            }
        }
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.a.h(r84Var, new iac(0, 1));
        r84Var.C();
        r84Var.m0(new qc0(-9223372036854775807L));
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
