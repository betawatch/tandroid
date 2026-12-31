// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m5g implements w94 {
    public y94 a;
    public m8f b;
    public byte c;
    public long d;
    public k5g e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = pjf.a;
        byte b = this.c;
        if (b == 0) {
            a7i.q(((ec3) x94Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((ec3) x94Var).j(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            ec3 ec3Var = (ec3) x94Var;
            if (!krg.a(ec3Var)) {
                throw k48.a("Unsupported or unrecognized wav file type.", null);
            }
            ec3Var.j((int) (ec3Var.i() - ec3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            h48 h48Var = new h48(8);
            n5g a = n5g.a((ec3) x94Var, h48Var);
            if (a.a != 1685272116) {
                ((ec3) x94Var).f = 0;
            } else {
                ec3 ec3Var2 = (ec3) x94Var;
                ec3Var2.a(8, false);
                h48Var.N(0);
                ec3Var2.f(h48Var.a, 0, 8, false);
                j = h48Var.p();
                ec3Var2.j(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    une.a();
                    return 0;
                }
                a7i.q(this.g != -1);
                long j2 = this.g - ((ec3) x94Var).d;
                k5g k5gVar = this.e;
                k5gVar.getClass();
                return k5gVar.a((ec3) x94Var, j2) ? -1 : 0;
            }
            ((ec3) x94Var).f = 0;
            ec3 ec3Var3 = (ec3) x94Var;
            n5g b2 = krg.b(1684108385, ec3Var3, new h48(8));
            ec3Var3.j(8, false);
            Pair create = Pair.create(Long.valueOf(ec3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = ec3Var3.c;
            if (j5 != -1 && j4 > j5) {
                log.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            k5g k5gVar2 = this.e;
            k5gVar2.getClass();
            k5gVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        h48 h48Var2 = new h48(16);
        long j6 = krg.b(1718449184, (ec3) x94Var, h48Var2).b;
        a7i.q(j6 >= 16);
        ec3 ec3Var4 = (ec3) x94Var;
        ec3Var4.f(h48Var2.a, 0, 16, false);
        h48Var2.N(0);
        int t = h48Var2.t();
        int t2 = h48Var2.t();
        int s = h48Var2.s();
        h48Var2.s();
        int t3 = h48Var2.t();
        int t4 = h48Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            ec3Var4.f(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                h48 h48Var3 = new h48(bArr);
                h48Var3.t();
                int t5 = h48Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw k48.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = h48Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw k48.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = h48Var3.t();
                byte[] bArr2 = new byte[14];
                h48Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, krg.a) && !Arrays.equals(bArr2, krg.b)) {
                    throw k48.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                ec3Var4.j((int) (ec3Var4.i() - ec3Var4.d), false);
                im2 im2Var = new im2();
                im2Var.a = t2;
                im2Var.b = s;
                im2Var.c = t3;
                im2Var.d = t4;
                im2Var.e = bArr;
                im2Var.f = i;
                if (i2 != 17) {
                    this.e = new j5g(this.a, this.b, im2Var);
                } else if (i2 == 6) {
                    this.e = new l5g(this.a, this.b, im2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new l5g(this.a, this.b, im2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = pjf.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw k48.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new l5g(this.a, this.b, im2Var, "audio/raw", i3);
                        }
                    }
                    H = pjf.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = pjf.b;
        }
        i = 0;
        i2 = t;
        ec3Var4.j((int) (ec3Var4.i() - ec3Var4.d), false);
        im2 im2Var2 = new im2();
        im2Var2.a = t2;
        im2Var2.b = s;
        im2Var2.c = t3;
        im2Var2.d = t4;
        im2Var2.e = bArr;
        im2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        return krg.a((ec3) x94Var);
    }

    @Override // w94
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        k5g k5gVar = this.e;
        if (k5gVar != null) {
            k5gVar.b(j2);
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.a = y94Var;
        this.b = y94Var.D1(0, 1);
        y94Var.O0();
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
