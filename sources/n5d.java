// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n5d implements ma4 {
    public oa4 a;
    public jac b;
    public byte c;
    public long d;
    public l5d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = wkc.a;
        byte b = this.c;
        if (b == 0) {
            p5f.p(((md3) na4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((md3) na4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            md3 md3Var = (md3) na4Var;
            if (!nrd.a(md3Var)) {
                throw c68.a("Unsupported or unrecognized wav file type.", null);
            }
            md3Var.l((int) (md3Var.f() - md3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            z58 z58Var = new z58(8);
            o5d a = o5d.a((md3) na4Var, z58Var);
            if (a.a != 1685272116) {
                ((md3) na4Var).f = 0;
            } else {
                md3 md3Var2 = (md3) na4Var;
                md3Var2.a(8, false);
                z58Var.N(0);
                md3Var2.d(z58Var.a, 0, 8, false);
                j = z58Var.p();
                md3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    bqb.b();
                    return 0;
                }
                p5f.p(this.g != -1);
                long j2 = this.g - ((md3) na4Var).d;
                l5d l5dVar = this.e;
                l5dVar.getClass();
                return l5dVar.a((md3) na4Var, j2) ? -1 : 0;
            }
            ((md3) na4Var).f = 0;
            md3 md3Var3 = (md3) na4Var;
            o5d b2 = nrd.b(1684108385, md3Var3, new z58(8));
            md3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(md3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = md3Var3.c;
            if (j5 != -1 && j4 > j5) {
                ood.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            l5d l5dVar2 = this.e;
            l5dVar2.getClass();
            l5dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        z58 z58Var2 = new z58(16);
        long j6 = nrd.b(1718449184, (md3) na4Var, z58Var2).b;
        p5f.p(j6 >= 16);
        md3 md3Var4 = (md3) na4Var;
        md3Var4.d(z58Var2.a, 0, 16, false);
        z58Var2.N(0);
        int t = z58Var2.t();
        int t2 = z58Var2.t();
        int s = z58Var2.s();
        z58Var2.s();
        int t3 = z58Var2.t();
        int t4 = z58Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            md3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                z58 z58Var3 = new z58(bArr);
                z58Var3.t();
                int t5 = z58Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw c68.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = z58Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw c68.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = z58Var3.t();
                byte[] bArr3 = new byte[14];
                z58Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, nrd.a) && !Arrays.equals(bArr3, nrd.b)) {
                    throw c68.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                md3Var4.l((int) (md3Var4.f() - md3Var4.d), false);
                ew9 ew9Var = new ew9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new k5d(this.a, this.b, ew9Var);
                } else if (i == 6) {
                    this.e = new m5d(this.a, this.b, ew9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new m5d(this.a, this.b, ew9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = wkc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw c68.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new m5d(this.a, this.b, ew9Var, "audio/raw", i3);
                        }
                    }
                    F = wkc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = wkc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        md3Var4.l((int) (md3Var4.f() - md3Var4.d), false);
        ew9 ew9Var2 = new ew9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        return nrd.a((md3) na4Var);
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        l5d l5dVar = this.e;
        if (l5dVar != null) {
            l5dVar.b(j2);
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.a = oa4Var;
        this.b = oa4Var.m0(0, 1);
        oa4Var.A();
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
