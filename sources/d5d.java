// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d5d implements la4 {
    public na4 a;
    public dac b;
    public byte c;
    public long d;
    public b5d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = nkc.a;
        byte b = this.c;
        if (b == 0) {
            g5f.p(((kd3) ma4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((kd3) ma4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            kd3 kd3Var = (kd3) ma4Var;
            if (!grd.a(kd3Var)) {
                throw r58.a("Unsupported or unrecognized wav file type.", null);
            }
            kd3Var.l((int) (kd3Var.f() - kd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            o58 o58Var = new o58(8);
            e5d a = e5d.a((kd3) ma4Var, o58Var);
            if (a.a != 1685272116) {
                ((kd3) ma4Var).f = 0;
            } else {
                kd3 kd3Var2 = (kd3) ma4Var;
                kd3Var2.a(8, false);
                o58Var.N(0);
                kd3Var2.d(o58Var.a, 0, 8, false);
                j = o58Var.p();
                kd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    xpb.b();
                    return 0;
                }
                g5f.p(this.g != -1);
                long j2 = this.g - ((kd3) ma4Var).d;
                b5d b5dVar = this.e;
                b5dVar.getClass();
                return b5dVar.a((kd3) ma4Var, j2) ? -1 : 0;
            }
            ((kd3) ma4Var).f = 0;
            kd3 kd3Var3 = (kd3) ma4Var;
            e5d b2 = grd.b(1684108385, kd3Var3, new o58(8));
            kd3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(kd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = kd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                hod.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            b5d b5dVar2 = this.e;
            b5dVar2.getClass();
            b5dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        o58 o58Var2 = new o58(16);
        long j6 = grd.b(1718449184, (kd3) ma4Var, o58Var2).b;
        g5f.p(j6 >= 16);
        kd3 kd3Var4 = (kd3) ma4Var;
        kd3Var4.d(o58Var2.a, 0, 16, false);
        o58Var2.N(0);
        int t = o58Var2.t();
        int t2 = o58Var2.t();
        int s = o58Var2.s();
        o58Var2.s();
        int t3 = o58Var2.t();
        int t4 = o58Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            kd3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                o58 o58Var3 = new o58(bArr);
                o58Var3.t();
                int t5 = o58Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw r58.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = o58Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw r58.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = o58Var3.t();
                byte[] bArr3 = new byte[14];
                o58Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, grd.a) && !Arrays.equals(bArr3, grd.b)) {
                    throw r58.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                kd3Var4.l((int) (kd3Var4.f() - kd3Var4.d), false);
                uv9 uv9Var = new uv9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new a5d(this.a, this.b, uv9Var);
                } else if (i == 6) {
                    this.e = new c5d(this.a, this.b, uv9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new c5d(this.a, this.b, uv9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = nkc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw r58.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new c5d(this.a, this.b, uv9Var, "audio/raw", i3);
                        }
                    }
                    F = nkc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = nkc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        kd3Var4.l((int) (kd3Var4.f() - kd3Var4.d), false);
        uv9 uv9Var2 = new uv9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        return grd.a((kd3) ma4Var);
    }

    @Override // la4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        b5d b5dVar = this.e;
        if (b5dVar != null) {
            b5dVar.b(j2);
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.a = na4Var;
        this.b = na4Var.o0(0, 1);
        na4Var.B();
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
