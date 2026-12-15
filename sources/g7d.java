// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class g7d implements bb4 {
    public db4 a;
    public dcc b;
    public byte c;
    public long d;
    public e7d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = nmc.a;
        byte b = this.c;
        if (b == 0) {
            k7f.p(((yd3) cb4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((yd3) cb4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            yd3 yd3Var = (yd3) cb4Var;
            if (!itd.a(yd3Var)) {
                throw v68.a("Unsupported or unrecognized wav file type.", null);
            }
            yd3Var.l((int) (yd3Var.g() - yd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            s68 s68Var = new s68(8);
            h7d a = h7d.a((yd3) cb4Var, s68Var);
            if (a.a != 1685272116) {
                ((yd3) cb4Var).f = 0;
            } else {
                yd3 yd3Var2 = (yd3) cb4Var;
                yd3Var2.a(8, false);
                s68Var.N(0);
                yd3Var2.f(s68Var.a, 0, 8, false);
                j = s68Var.p();
                yd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    prb.a();
                    return 0;
                }
                k7f.p(this.g != -1);
                long j2 = this.g - ((yd3) cb4Var).d;
                e7d e7dVar = this.e;
                e7dVar.getClass();
                return e7dVar.a((yd3) cb4Var, j2) ? -1 : 0;
            }
            ((yd3) cb4Var).f = 0;
            yd3 yd3Var3 = (yd3) cb4Var;
            h7d b2 = itd.b(1684108385, yd3Var3, new s68(8));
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
                jqd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            e7d e7dVar2 = this.e;
            e7dVar2.getClass();
            e7dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        s68 s68Var2 = new s68(16);
        long j6 = itd.b(1718449184, (yd3) cb4Var, s68Var2).b;
        k7f.p(j6 >= 16);
        yd3 yd3Var4 = (yd3) cb4Var;
        yd3Var4.f(s68Var2.a, 0, 16, false);
        s68Var2.N(0);
        int t = s68Var2.t();
        int t2 = s68Var2.t();
        int s = s68Var2.s();
        s68Var2.s();
        int t3 = s68Var2.t();
        int t4 = s68Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            yd3Var4.f(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                s68 s68Var3 = new s68(bArr);
                s68Var3.t();
                int t5 = s68Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw v68.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = s68Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw v68.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = s68Var3.t();
                byte[] bArr3 = new byte[14];
                s68Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, itd.a) && !Arrays.equals(bArr3, itd.b)) {
                    throw v68.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                yd3Var4.l((int) (yd3Var4.g() - yd3Var4.d), false);
                ex9 ex9Var = new ex9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new d7d(this.a, this.b, ex9Var);
                } else if (i == 6) {
                    this.e = new f7d(this.a, this.b, ex9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new f7d(this.a, this.b, ex9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = nmc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw v68.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new f7d(this.a, this.b, ex9Var, "audio/raw", i3);
                        }
                    }
                    F = nmc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = nmc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        yd3Var4.l((int) (yd3Var4.g() - yd3Var4.d), false);
        ex9 ex9Var2 = new ex9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        return itd.a((yd3) cb4Var);
    }

    @Override // bb4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        e7d e7dVar = this.e;
        if (e7dVar != null) {
            e7dVar.b(j2);
        }
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.a = db4Var;
        this.b = db4Var.m0(0, 1);
        db4Var.C();
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
