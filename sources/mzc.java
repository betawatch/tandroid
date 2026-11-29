// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mzc implements h94 {
    public j94 a;
    public y4c b;
    public byte c;
    public long d;
    public kzc e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = ifc.a;
        byte b = this.c;
        if (b == 0) {
            kze.p(((kc3) i94Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((kc3) i94Var).m(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            kc3 kc3Var = (kc3) i94Var;
            if (!pld.a(kc3Var)) {
                throw q08.a("Unsupported or unrecognized wav file type.", null);
            }
            kc3Var.m((int) (kc3Var.e() - kc3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            n08 n08Var = new n08(8);
            nzc a = nzc.a((kc3) i94Var, n08Var);
            if (a.a != 1685272116) {
                ((kc3) i94Var).f = 0;
            } else {
                kc3 kc3Var2 = (kc3) i94Var;
                kc3Var2.a(8, false);
                n08Var.N(0);
                kc3Var2.d(n08Var.a, 0, 8, false);
                j = n08Var.p();
                kc3Var2.m(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    okb.c();
                    return 0;
                }
                kze.p(this.g != -1);
                long j2 = this.g - ((kc3) i94Var).d;
                kzc kzcVar = this.e;
                kzcVar.getClass();
                return kzcVar.a((kc3) i94Var, j2) ? -1 : 0;
            }
            ((kc3) i94Var).f = 0;
            kc3 kc3Var3 = (kc3) i94Var;
            nzc b2 = pld.b(1684108385, kc3Var3, new n08(8));
            kc3Var3.m(8, false);
            Pair create = Pair.create(Long.valueOf(kc3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = kc3Var3.c;
            if (j5 != -1 && j4 > j5) {
                rid.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            kzc kzcVar2 = this.e;
            kzcVar2.getClass();
            kzcVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        n08 n08Var2 = new n08(16);
        long j6 = pld.b(1718449184, (kc3) i94Var, n08Var2).b;
        kze.p(j6 >= 16);
        kc3 kc3Var4 = (kc3) i94Var;
        kc3Var4.d(n08Var2.a, 0, 16, false);
        n08Var2.N(0);
        int t = n08Var2.t();
        int t2 = n08Var2.t();
        int s = n08Var2.s();
        n08Var2.s();
        int t3 = n08Var2.t();
        int t4 = n08Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            kc3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                n08 n08Var3 = new n08(bArr);
                n08Var3.t();
                int t5 = n08Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw q08.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = n08Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw q08.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = n08Var3.t();
                byte[] bArr3 = new byte[14];
                n08Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, pld.a) && !Arrays.equals(bArr3, pld.b)) {
                    throw q08.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                kc3Var4.m((int) (kc3Var4.e() - kc3Var4.d), false);
                ar9 ar9Var = new ar9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new jzc(this.a, this.b, ar9Var);
                } else if (i == 6) {
                    this.e = new lzc(this.a, this.b, ar9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new lzc(this.a, this.b, ar9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = ifc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw q08.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new lzc(this.a, this.b, ar9Var, "audio/raw", i3);
                        }
                    }
                    F = ifc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = ifc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        kc3Var4.m((int) (kc3Var4.e() - kc3Var4.d), false);
        ar9 ar9Var2 = new ar9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        return pld.a((kc3) i94Var);
    }

    @Override // h94
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        kzc kzcVar = this.e;
        if (kzcVar != null) {
            kzcVar.b(j2);
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.a = j94Var;
        this.b = j94Var.e0(0, 1);
        j94Var.B();
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
