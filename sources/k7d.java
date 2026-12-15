// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k7d implements cb4 {
    public eb4 a;
    public hcc b;
    public byte c;
    public long d;
    public i7d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = smc.a;
        byte b = this.c;
        if (b == 0) {
            o7f.p(((yd3) db4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((yd3) db4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            yd3 yd3Var = (yd3) db4Var;
            if (!mtd.a(yd3Var)) {
                throw y68.a("Unsupported or unrecognized wav file type.", null);
            }
            yd3Var.l((int) (yd3Var.g() - yd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            v68 v68Var = new v68(8);
            l7d a = l7d.a((yd3) db4Var, v68Var);
            if (a.a != 1685272116) {
                ((yd3) db4Var).f = 0;
            } else {
                yd3 yd3Var2 = (yd3) db4Var;
                yd3Var2.a(8, false);
                v68Var.N(0);
                yd3Var2.f(v68Var.a, 0, 8, false);
                j = v68Var.p();
                yd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    vrb.a();
                    return 0;
                }
                o7f.p(this.g != -1);
                long j2 = this.g - ((yd3) db4Var).d;
                i7d i7dVar = this.e;
                i7dVar.getClass();
                return i7dVar.a((yd3) db4Var, j2) ? -1 : 0;
            }
            ((yd3) db4Var).f = 0;
            yd3 yd3Var3 = (yd3) db4Var;
            l7d b2 = mtd.b(1684108385, yd3Var3, new v68(8));
            yd3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(yd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = yd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                nqd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            i7d i7dVar2 = this.e;
            i7dVar2.getClass();
            i7dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        v68 v68Var2 = new v68(16);
        long j6 = mtd.b(1718449184, (yd3) db4Var, v68Var2).b;
        o7f.p(j6 >= 16);
        yd3 yd3Var4 = (yd3) db4Var;
        yd3Var4.f(v68Var2.a, 0, 16, false);
        v68Var2.N(0);
        int t = v68Var2.t();
        int t2 = v68Var2.t();
        int s = v68Var2.s();
        v68Var2.s();
        int t3 = v68Var2.t();
        int t4 = v68Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            yd3Var4.f(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                v68 v68Var3 = new v68(bArr);
                v68Var3.t();
                int t5 = v68Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw y68.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = v68Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw y68.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = v68Var3.t();
                byte[] bArr3 = new byte[14];
                v68Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, mtd.a) && !Arrays.equals(bArr3, mtd.b)) {
                    throw y68.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                yd3Var4.l((int) (yd3Var4.g() - yd3Var4.d), false);
                hx9 hx9Var = new hx9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new h7d(this.a, this.b, hx9Var);
                } else if (i == 6) {
                    this.e = new j7d(this.a, this.b, hx9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new j7d(this.a, this.b, hx9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = smc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw y68.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new j7d(this.a, this.b, hx9Var, "audio/raw", i3);
                        }
                    }
                    F = smc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = smc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        yd3Var4.l((int) (yd3Var4.g() - yd3Var4.d), false);
        hx9 hx9Var2 = new hx9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        return mtd.a((yd3) db4Var);
    }

    @Override // cb4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        i7d i7dVar = this.e;
        if (i7dVar != null) {
            i7dVar.b(j2);
        }
    }

    @Override // cb4
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.a = eb4Var;
        this.b = eb4Var.m0(0, 1);
        eb4Var.C();
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
