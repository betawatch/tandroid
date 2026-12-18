// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h4 implements pe4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final jd8 b = new jd8(TLObject.FLAG_14);
    public boolean c;

    @Override // pe4
    public final int b(qe4 qe4Var, w31 w31Var) {
        jd8 jd8Var = this.b;
        int read = ((tf3) qe4Var).read(jd8Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        jd8Var.N(0);
        jd8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(jd8Var);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        return false;
     */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var;
        int i;
        jd8 jd8Var = new jd8(10);
        int i2 = 0;
        while (true) {
            tf3Var = (tf3) qe4Var;
            tf3Var.l(jd8Var.a, 0, 10, false);
            jd8Var.N(0);
            if (jd8Var.D() != 4801587) {
                break;
            }
            jd8Var.O(3);
            int z = jd8Var.z();
            i2 += z + 10;
            tf3Var.a(z, false);
        }
        tf3Var.f = 0;
        tf3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            tf3Var.l(jd8Var.a, 0, 7, false);
            jd8Var.N(0);
            int H = jd8Var.H();
            if (H != 44096 && H != 44097) {
                tf3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                tf3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = jd8Var.a;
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
                tf3Var.a(i - 7, false);
            }
        }
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.a.h(re4Var, new mpc(0, 1));
        re4Var.E0();
        re4Var.S1(new ke0(-9223372036854775807L));
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
