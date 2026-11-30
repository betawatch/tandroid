// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class czc implements n84 {
    public p84 a;
    public o4c b;
    public byte c;
    public long d;
    public azc e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = xec.a;
        byte b = this.c;
        if (b == 0) {
            yye.p(((lb3) o84Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((lb3) o84Var).m(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            lb3 lb3Var = (lb3) o84Var;
            if (!ald.a(lb3Var)) {
                throw e08.a("Unsupported or unrecognized wav file type.", null);
            }
            lb3Var.m((int) (lb3Var.e() - lb3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            b08 b08Var = new b08(8);
            dzc a = dzc.a((lb3) o84Var, b08Var);
            if (a.a != 1685272116) {
                ((lb3) o84Var).f = 0;
            } else {
                lb3 lb3Var2 = (lb3) o84Var;
                lb3Var2.a(8, false);
                b08Var.N(0);
                lb3Var2.d(b08Var.a, 0, 8, false);
                j = b08Var.p();
                lb3Var2.m(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    wtb.g();
                    return 0;
                }
                yye.p(this.g != -1);
                long j2 = this.g - ((lb3) o84Var).d;
                azc azcVar = this.e;
                azcVar.getClass();
                return azcVar.a((lb3) o84Var, j2) ? -1 : 0;
            }
            ((lb3) o84Var).f = 0;
            lb3 lb3Var3 = (lb3) o84Var;
            dzc b2 = ald.b(1684108385, lb3Var3, new b08(8));
            lb3Var3.m(8, false);
            Pair create = Pair.create(Long.valueOf(lb3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = lb3Var3.c;
            if (j5 != -1 && j4 > j5) {
                bid.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            azc azcVar2 = this.e;
            azcVar2.getClass();
            azcVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        b08 b08Var2 = new b08(16);
        long j6 = ald.b(1718449184, (lb3) o84Var, b08Var2).b;
        yye.p(j6 >= 16);
        lb3 lb3Var4 = (lb3) o84Var;
        lb3Var4.d(b08Var2.a, 0, 16, false);
        b08Var2.N(0);
        int t = b08Var2.t();
        int t2 = b08Var2.t();
        int s = b08Var2.s();
        b08Var2.s();
        int t3 = b08Var2.t();
        int t4 = b08Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            lb3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                b08 b08Var3 = new b08(bArr);
                b08Var3.t();
                int t5 = b08Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw e08.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = b08Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw e08.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = b08Var3.t();
                byte[] bArr3 = new byte[14];
                b08Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, ald.a) && !Arrays.equals(bArr3, ald.b)) {
                    throw e08.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                lb3Var4.m((int) (lb3Var4.e() - lb3Var4.d), false);
                qq9 qq9Var = new qq9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new zyc(this.a, this.b, qq9Var);
                } else if (i == 6) {
                    this.e = new bzc(this.a, this.b, qq9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new bzc(this.a, this.b, qq9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = xec.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw e08.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new bzc(this.a, this.b, qq9Var, "audio/raw", i3);
                        }
                    }
                    F = xec.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = xec.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        lb3Var4.m((int) (lb3Var4.e() - lb3Var4.d), false);
        qq9 qq9Var2 = new qq9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        return ald.a((lb3) o84Var);
    }

    @Override // n84
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        azc azcVar = this.e;
        if (azcVar != null) {
            azcVar.b(j2);
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.a = p84Var;
        this.b = p84Var.e0(0, 1);
        p84Var.D();
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
