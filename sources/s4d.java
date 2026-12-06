// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class s4d implements ia4 {
    public ka4 a;
    public p9c b;
    public byte c;
    public long d;
    public q4d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = dkc.a;
        byte b = this.c;
        if (b == 0) {
            u4f.p(((hd3) ja4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((hd3) ja4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            hd3 hd3Var = (hd3) ja4Var;
            if (!uqd.a(hd3Var)) {
                throw u48.a("Unsupported or unrecognized wav file type.", null);
            }
            hd3Var.l((int) (hd3Var.f() - hd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            r48 r48Var = new r48(8);
            t4d a = t4d.a((hd3) ja4Var, r48Var);
            if (a.a != 1685272116) {
                ((hd3) ja4Var).f = 0;
            } else {
                hd3 hd3Var2 = (hd3) ja4Var;
                hd3Var2.a(8, false);
                r48Var.N(0);
                hd3Var2.d(r48Var.a, 0, 8, false);
                j = r48Var.p();
                hd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    fpb.b();
                    return 0;
                }
                u4f.p(this.g != -1);
                long j2 = this.g - ((hd3) ja4Var).d;
                q4d q4dVar = this.e;
                q4dVar.getClass();
                return q4dVar.a((hd3) ja4Var, j2) ? -1 : 0;
            }
            ((hd3) ja4Var).f = 0;
            hd3 hd3Var3 = (hd3) ja4Var;
            t4d b2 = uqd.b(1684108385, hd3Var3, new r48(8));
            hd3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(hd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = hd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                vnd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            q4d q4dVar2 = this.e;
            q4dVar2.getClass();
            q4dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        r48 r48Var2 = new r48(16);
        long j6 = uqd.b(1718449184, (hd3) ja4Var, r48Var2).b;
        u4f.p(j6 >= 16);
        hd3 hd3Var4 = (hd3) ja4Var;
        hd3Var4.d(r48Var2.a, 0, 16, false);
        r48Var2.N(0);
        int t = r48Var2.t();
        int t2 = r48Var2.t();
        int s = r48Var2.s();
        r48Var2.s();
        int t3 = r48Var2.t();
        int t4 = r48Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            hd3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                r48 r48Var3 = new r48(bArr);
                r48Var3.t();
                int t5 = r48Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw u48.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = r48Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw u48.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = r48Var3.t();
                byte[] bArr3 = new byte[14];
                r48Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, uqd.a) && !Arrays.equals(bArr3, uqd.b)) {
                    throw u48.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                hd3Var4.l((int) (hd3Var4.f() - hd3Var4.d), false);
                iv9 iv9Var = new iv9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new p4d(this.a, this.b, iv9Var);
                } else if (i == 6) {
                    this.e = new r4d(this.a, this.b, iv9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new r4d(this.a, this.b, iv9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = dkc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw u48.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new r4d(this.a, this.b, iv9Var, "audio/raw", i3);
                        }
                    }
                    F = dkc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = dkc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        hd3Var4.l((int) (hd3Var4.f() - hd3Var4.d), false);
        iv9 iv9Var2 = new iv9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        return uqd.a((hd3) ja4Var);
    }

    @Override // ia4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        q4d q4dVar = this.e;
        if (q4dVar != null) {
            q4dVar.b(j2);
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.a = ka4Var;
        this.b = ka4Var.a0(0, 1);
        ka4Var.B();
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
