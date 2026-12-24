// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gkd implements tf4 {
    public vf4 a;
    public vmc b;
    public byte c;
    public long d;
    public ekd e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = ayc.a;
        byte b = this.c;
        if (b == 0) {
            alf.q(((xg3) uf4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((xg3) uf4Var).i(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            xg3 xg3Var = (xg3) uf4Var;
            if (!j6e.a(xg3Var)) {
                throw bf8.a("Unsupported or unrecognized wav file type.", null);
            }
            xg3Var.i((int) (xg3Var.m() - xg3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            ye8 ye8Var = new ye8(8);
            hkd a = hkd.a((xg3) uf4Var, ye8Var);
            if (a.a != 1685272116) {
                ((xg3) uf4Var).f = 0;
            } else {
                xg3 xg3Var2 = (xg3) uf4Var;
                xg3Var2.a(8, false);
                ye8Var.N(0);
                xg3Var2.h(ye8Var.a, 0, 8, false);
                j = ye8Var.p();
                xg3Var2.i(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    w5c.e();
                    return 0;
                }
                alf.q(this.g != -1);
                long j2 = this.g - ((xg3) uf4Var).d;
                ekd ekdVar = this.e;
                ekdVar.getClass();
                return ekdVar.a((xg3) uf4Var, j2) ? -1 : 0;
            }
            ((xg3) uf4Var).f = 0;
            xg3 xg3Var3 = (xg3) uf4Var;
            hkd b2 = j6e.b(1684108385, xg3Var3, new ye8(8));
            xg3Var3.i(8, false);
            Pair create = Pair.create(Long.valueOf(xg3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = xg3Var3.c;
            if (j5 != -1 && j4 > j5) {
                j3e.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            ekd ekdVar2 = this.e;
            ekdVar2.getClass();
            ekdVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        ye8 ye8Var2 = new ye8(16);
        long j6 = j6e.b(1718449184, (xg3) uf4Var, ye8Var2).b;
        alf.q(j6 >= 16);
        xg3 xg3Var4 = (xg3) uf4Var;
        xg3Var4.h(ye8Var2.a, 0, 16, false);
        ye8Var2.N(0);
        int t = ye8Var2.t();
        int t2 = ye8Var2.t();
        int s = ye8Var2.s();
        ye8Var2.s();
        int t3 = ye8Var2.t();
        int t4 = ye8Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            xg3Var4.h(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                ye8 ye8Var3 = new ye8(bArr);
                ye8Var3.t();
                int t5 = ye8Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw bf8.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = ye8Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw bf8.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = ye8Var3.t();
                byte[] bArr2 = new byte[14];
                ye8Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, j6e.a) && !Arrays.equals(bArr2, j6e.b)) {
                    throw bf8.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                xg3Var4.i((int) (xg3Var4.m() - xg3Var4.d), false);
                sq2 sq2Var = new sq2();
                sq2Var.a = t2;
                sq2Var.b = s;
                sq2Var.c = t3;
                sq2Var.d = t4;
                sq2Var.e = bArr;
                sq2Var.f = i;
                if (i2 != 17) {
                    this.e = new dkd(this.a, this.b, sq2Var);
                } else if (i2 == 6) {
                    this.e = new fkd(this.a, this.b, sq2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new fkd(this.a, this.b, sq2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = ayc.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw bf8.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new fkd(this.a, this.b, sq2Var, "audio/raw", i3);
                        }
                    }
                    H = ayc.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = ayc.b;
        }
        i = 0;
        i2 = t;
        xg3Var4.i((int) (xg3Var4.m() - xg3Var4.d), false);
        sq2 sq2Var2 = new sq2();
        sq2Var2.a = t2;
        sq2Var2.b = s;
        sq2Var2.c = t3;
        sq2Var2.d = t4;
        sq2Var2.e = bArr;
        sq2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        return j6e.a((xg3) uf4Var);
    }

    @Override // tf4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        ekd ekdVar = this.e;
        if (ekdVar != null) {
            ekdVar.b(j2);
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.a = vf4Var;
        this.b = vf4Var.n1(0, 1);
        vf4Var.a0();
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
