// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h4 implements lf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final td8 b = new td8(TLObject.FLAG_14);
    public boolean c;

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        td8 td8Var = this.b;
        int read = ((og3) mf4Var).read(td8Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        td8Var.N(0);
        td8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(td8Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(mf4 mf4Var) {
        og3 og3Var;
        int i;
        td8 td8Var = new td8(10);
        int i2 = 0;
        while (true) {
            og3Var = (og3) mf4Var;
            og3Var.e(td8Var.a, 0, 10, false);
            td8Var.N(0);
            if (td8Var.D() != 4801587) {
                break;
            }
            td8Var.O(3);
            int z = td8Var.z();
            i2 += z + 10;
            og3Var.a(z, false);
        }
        og3Var.f = 0;
        og3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            og3Var.e(td8Var.a, 0, 7, false);
            td8Var.N(0);
            int H = td8Var.H();
            if (H != 44096 && H != 44097) {
                og3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                og3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = td8Var.a;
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
                og3Var.a(i - 7, false);
            }
        }
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.a.g(nf4Var, new j9e(0, 1));
        nf4Var.S();
        nf4Var.E0(new if0(-9223372036854775807L));
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
