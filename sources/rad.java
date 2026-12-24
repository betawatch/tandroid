// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rad implements za4 {
    public bb4 a;
    public wec b;
    public byte c;
    public long d;
    public pad e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = spc.a;
        byte b = this.c;
        if (b == 0) {
            vaf.p(((sd3) ab4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((sd3) ab4Var).m(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            sd3 sd3Var = (sd3) ab4Var;
            if (!uwd.a(sd3Var)) {
                throw p88.a("Unsupported or unrecognized wav file type.", null);
            }
            sd3Var.m((int) (sd3Var.e() - sd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            m88 m88Var = new m88(8);
            sad a = sad.a((sd3) ab4Var, m88Var);
            if (a.a != 1685272116) {
                ((sd3) ab4Var).f = 0;
            } else {
                sd3 sd3Var2 = (sd3) ab4Var;
                sd3Var2.a(8, false);
                m88Var.N(0);
                sd3Var2.d(m88Var.a, 0, 8, false);
                j = m88Var.p();
                sd3Var2.m(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    cub.a();
                    return 0;
                }
                vaf.p(this.g != -1);
                long j2 = this.g - ((sd3) ab4Var).d;
                pad padVar = this.e;
                padVar.getClass();
                return padVar.a((sd3) ab4Var, j2) ? -1 : 0;
            }
            ((sd3) ab4Var).f = 0;
            sd3 sd3Var3 = (sd3) ab4Var;
            sad b2 = uwd.b(1684108385, sd3Var3, new m88(8));
            sd3Var3.m(8, false);
            Pair create = Pair.create(Long.valueOf(sd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = sd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                rtd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            pad padVar2 = this.e;
            padVar2.getClass();
            padVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        m88 m88Var2 = new m88(16);
        long j6 = uwd.b(1718449184, (sd3) ab4Var, m88Var2).b;
        vaf.p(j6 >= 16);
        sd3 sd3Var4 = (sd3) ab4Var;
        sd3Var4.d(m88Var2.a, 0, 16, false);
        m88Var2.N(0);
        int t = m88Var2.t();
        int t2 = m88Var2.t();
        int s = m88Var2.s();
        m88Var2.s();
        int t3 = m88Var2.t();
        int t4 = m88Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            sd3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                m88 m88Var3 = new m88(bArr);
                m88Var3.t();
                int t5 = m88Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw p88.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = m88Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw p88.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = m88Var3.t();
                byte[] bArr3 = new byte[14];
                m88Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, uwd.a) && !Arrays.equals(bArr3, uwd.b)) {
                    throw p88.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                sd3Var4.m((int) (sd3Var4.e() - sd3Var4.d), false);
                cz9 cz9Var = new cz9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new oad(this.a, this.b, cz9Var);
                } else if (i == 6) {
                    this.e = new qad(this.a, this.b, cz9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new qad(this.a, this.b, cz9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = spc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw p88.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new qad(this.a, this.b, cz9Var, "audio/raw", i3);
                        }
                    }
                    F = spc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = spc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        sd3Var4.m((int) (sd3Var4.e() - sd3Var4.d), false);
        cz9 cz9Var2 = new cz9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        return uwd.a((sd3) ab4Var);
    }

    @Override // za4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        pad padVar = this.e;
        if (padVar != null) {
            padVar.b(j2);
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
        this.b = bb4Var.r0(0, 1);
        bb4Var.j0();
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
