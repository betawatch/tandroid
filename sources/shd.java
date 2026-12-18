// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class shd implements pe4 {
    public re4 a;
    public rkc b;
    public byte c;
    public long d;
    public qhd e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = ovc.a;
        byte b = this.c;
        if (b == 0) {
            nif.q(((tf3) qe4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((tf3) qe4Var).h(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            tf3 tf3Var = (tf3) qe4Var;
            if (!u3e.a(tf3Var)) {
                throw md8.a("Unsupported or unrecognized wav file type.", null);
            }
            tf3Var.h((int) (tf3Var.m() - tf3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            jd8 jd8Var = new jd8(8);
            thd a = thd.a((tf3) qe4Var, jd8Var);
            if (a.a != 1685272116) {
                ((tf3) qe4Var).f = 0;
            } else {
                tf3 tf3Var2 = (tf3) qe4Var;
                tf3Var2.a(8, false);
                jd8Var.N(0);
                tf3Var2.l(jd8Var.a, 0, 8, false);
                j = jd8Var.p();
                tf3Var2.h(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    wzb.a();
                    return 0;
                }
                nif.q(this.g != -1);
                long j2 = this.g - ((tf3) qe4Var).d;
                qhd qhdVar = this.e;
                qhdVar.getClass();
                return qhdVar.a((tf3) qe4Var, j2) ? -1 : 0;
            }
            ((tf3) qe4Var).f = 0;
            tf3 tf3Var3 = (tf3) qe4Var;
            thd b2 = u3e.b(1684108385, tf3Var3, new jd8(8));
            tf3Var3.h(8, false);
            Pair create = Pair.create(Long.valueOf(tf3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = tf3Var3.c;
            if (j5 != -1 && j4 > j5) {
                v0e.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            qhd qhdVar2 = this.e;
            qhdVar2.getClass();
            qhdVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        jd8 jd8Var2 = new jd8(16);
        long j6 = u3e.b(1718449184, (tf3) qe4Var, jd8Var2).b;
        nif.q(j6 >= 16);
        tf3 tf3Var4 = (tf3) qe4Var;
        tf3Var4.l(jd8Var2.a, 0, 16, false);
        jd8Var2.N(0);
        int t = jd8Var2.t();
        int t2 = jd8Var2.t();
        int s = jd8Var2.s();
        jd8Var2.s();
        int t3 = jd8Var2.t();
        int t4 = jd8Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            tf3Var4.l(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                jd8 jd8Var3 = new jd8(bArr);
                jd8Var3.t();
                int t5 = jd8Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw md8.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = jd8Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw md8.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = jd8Var3.t();
                byte[] bArr2 = new byte[14];
                jd8Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, u3e.a) && !Arrays.equals(bArr2, u3e.b)) {
                    throw md8.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                tf3Var4.h((int) (tf3Var4.m() - tf3Var4.d), false);
                qp2 qp2Var = new qp2();
                qp2Var.a = t2;
                qp2Var.b = s;
                qp2Var.c = t3;
                qp2Var.d = t4;
                qp2Var.e = bArr;
                qp2Var.f = i;
                if (i2 != 17) {
                    this.e = new phd(this.a, this.b, qp2Var);
                } else if (i2 == 6) {
                    this.e = new rhd(this.a, this.b, qp2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new rhd(this.a, this.b, qp2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = ovc.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw md8.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new rhd(this.a, this.b, qp2Var, "audio/raw", i3);
                        }
                    }
                    H = ovc.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = ovc.b;
        }
        i = 0;
        i2 = t;
        tf3Var4.h((int) (tf3Var4.m() - tf3Var4.d), false);
        qp2 qp2Var2 = new qp2();
        qp2Var2.a = t2;
        qp2Var2.b = s;
        qp2Var2.c = t3;
        qp2Var2.d = t4;
        qp2Var2.e = bArr;
        qp2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        return u3e.a((tf3) qe4Var);
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        qhd qhdVar = this.e;
        if (qhdVar != null) {
            qhdVar.b(j2);
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.a = re4Var;
        this.b = re4Var.I1(0, 1);
        re4Var.E0();
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
