// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j4 implements e84 {
    public final i4 a = new i4(null, 0, "audio/ac4", (byte) 1);
    public final r18 b = new r18(TLObject.FLAG_14);
    public boolean c;

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        r18 r18Var = this.b;
        int read = ((ab3) f84Var).read(r18Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        r18Var.N(0);
        r18Var.M(read);
        boolean z = this.c;
        i4 i4Var = this.a;
        if (!z) {
            i4Var.o = 0L;
            this.c = true;
        }
        i4Var.a(r18Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(f84 f84Var) {
        ab3 ab3Var;
        int i;
        r18 r18Var = new r18(10);
        int i2 = 0;
        while (true) {
            ab3Var = (ab3) f84Var;
            ab3Var.j(r18Var.a, 0, 10, false);
            r18Var.N(0);
            if (r18Var.D() != 4801587) {
                break;
            }
            r18Var.O(3);
            int z = r18Var.z();
            i2 += z + 10;
            ab3Var.a(z, false);
        }
        ab3Var.f = 0;
        ab3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ab3Var.j(r18Var.a, 0, 7, false);
            r18Var.N(0);
            int H = r18Var.H();
            if (H != 44096 && H != 44097) {
                ab3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                ab3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = r18Var.a;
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
                ab3Var.a(i - 7, false);
            }
        }
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.c = false;
        this.a.b();
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.a.f(g84Var, new ldf(0, 1));
        g84Var.J0();
        g84Var.I1(new je0(-9223372036854775807L));
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
