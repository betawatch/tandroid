// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v2d implements ea4 {
    public ga4 a;
    public u7c b;
    public byte c;
    public long d;
    public t2d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = gic.a;
        byte b = this.c;
        if (b == 0) {
            v2f.p(((bd3) fa4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((bd3) fa4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            bd3 bd3Var = (bd3) fa4Var;
            if (!apd.a(bd3Var)) {
                throw f38.a("Unsupported or unrecognized wav file type.", null);
            }
            bd3Var.l((int) (bd3Var.e() - bd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            c38 c38Var = new c38(8);
            w2d a = w2d.a((bd3) fa4Var, c38Var);
            if (a.a != 1685272116) {
                ((bd3) fa4Var).f = 0;
            } else {
                bd3 bd3Var2 = (bd3) fa4Var;
                bd3Var2.a(8, false);
                c38Var.N(0);
                bd3Var2.d(c38Var.a, 0, 8, false);
                j = c38Var.p();
                bd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    jnb.c();
                    return 0;
                }
                v2f.p(this.g != -1);
                long j2 = this.g - ((bd3) fa4Var).d;
                t2d t2dVar = this.e;
                t2dVar.getClass();
                return t2dVar.a((bd3) fa4Var, j2) ? -1 : 0;
            }
            ((bd3) fa4Var).f = 0;
            bd3 bd3Var3 = (bd3) fa4Var;
            w2d b2 = apd.b(1684108385, bd3Var3, new c38(8));
            bd3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(bd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = bd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                amd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            t2d t2dVar2 = this.e;
            t2dVar2.getClass();
            t2dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        c38 c38Var2 = new c38(16);
        long j6 = apd.b(1718449184, (bd3) fa4Var, c38Var2).b;
        v2f.p(j6 >= 16);
        bd3 bd3Var4 = (bd3) fa4Var;
        bd3Var4.d(c38Var2.a, 0, 16, false);
        c38Var2.N(0);
        int t = c38Var2.t();
        int t2 = c38Var2.t();
        int s = c38Var2.s();
        c38Var2.s();
        int t3 = c38Var2.t();
        int t4 = c38Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            bd3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                c38 c38Var3 = new c38(bArr);
                c38Var3.t();
                int t5 = c38Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw f38.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = c38Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw f38.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = c38Var3.t();
                byte[] bArr3 = new byte[14];
                c38Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, apd.a) && !Arrays.equals(bArr3, apd.b)) {
                    throw f38.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                bd3Var4.l((int) (bd3Var4.e() - bd3Var4.d), false);
                rt9 rt9Var = new rt9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new s2d(this.a, this.b, rt9Var);
                } else if (i == 6) {
                    this.e = new u2d(this.a, this.b, rt9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new u2d(this.a, this.b, rt9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = gic.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw f38.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new u2d(this.a, this.b, rt9Var, "audio/raw", i3);
                        }
                    }
                    F = gic.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = gic.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        bd3Var4.l((int) (bd3Var4.e() - bd3Var4.d), false);
        rt9 rt9Var2 = new rt9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return apd.a((bd3) fa4Var);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        t2d t2dVar = this.e;
        if (t2dVar != null) {
            t2dVar.b(j2);
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.a = ga4Var;
        this.b = ga4Var.e0(0, 1);
        ga4Var.B();
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
