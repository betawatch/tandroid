// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h4 implements za4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final m88 b = new m88(TLObject.FLAG_14);
    public boolean c;

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        m88 m88Var = this.b;
        int read = ((sd3) ab4Var).read(m88Var.a, 0, TLObject.FLAG_14);
        if (read == -1) {
            return -1;
        }
        m88Var.N(0);
        m88Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(m88Var);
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
        sd3 sd3Var;
        int i;
        m88 m88Var = new m88(10);
        int i2 = 0;
        while (true) {
            sd3Var = (sd3) ab4Var;
            sd3Var.d(m88Var.a, 0, 10, false);
            m88Var.N(0);
            if (m88Var.D() != 4801587) {
                break;
            }
            m88Var.O(3);
            int z = m88Var.z();
            i2 += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            sd3Var.d(m88Var.a, 0, 7, false);
            m88Var.N(0);
            int H = m88Var.H();
            if (H != 44096 && H != 44097) {
                sd3Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                sd3Var.a(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = m88Var.a;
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
                sd3Var.a(i - 7, false);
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
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a.h(bb4Var, new ljc(0, 1));
        bb4Var.j0();
        bb4Var.u0(new zd0(-9223372036854775807L));
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
