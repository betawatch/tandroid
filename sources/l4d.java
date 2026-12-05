// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class l4d implements ea4 {
    public ga4 a;
    public j9c b;
    public byte c;
    public long d;
    public j4d e;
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
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = wjc.a;
        byte b = this.c;
        if (b == 0) {
            q4f.p(((bd3) fa4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((bd3) fa4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            bd3 bd3Var = (bd3) fa4Var;
            if (!qqd.a(bd3Var)) {
                throw o48.a("Unsupported or unrecognized wav file type.", null);
            }
            bd3Var.l((int) (bd3Var.e() - bd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            l48 l48Var = new l48(8);
            m4d a = m4d.a((bd3) fa4Var, l48Var);
            if (a.a != 1685272116) {
                ((bd3) fa4Var).f = 0;
            } else {
                bd3 bd3Var2 = (bd3) fa4Var;
                bd3Var2.a(8, false);
                l48Var.N(0);
                bd3Var2.d(l48Var.a, 0, 8, false);
                j = l48Var.p();
                bd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    xob.b();
                    return 0;
                }
                q4f.p(this.g != -1);
                long j2 = this.g - ((bd3) fa4Var).d;
                j4d j4dVar = this.e;
                j4dVar.getClass();
                return j4dVar.a((bd3) fa4Var, j2) ? -1 : 0;
            }
            ((bd3) fa4Var).f = 0;
            bd3 bd3Var3 = (bd3) fa4Var;
            m4d b2 = qqd.b(1684108385, bd3Var3, new l48(8));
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
                qnd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            j4d j4dVar2 = this.e;
            j4dVar2.getClass();
            j4dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        l48 l48Var2 = new l48(16);
        long j6 = qqd.b(1718449184, (bd3) fa4Var, l48Var2).b;
        q4f.p(j6 >= 16);
        bd3 bd3Var4 = (bd3) fa4Var;
        bd3Var4.d(l48Var2.a, 0, 16, false);
        l48Var2.N(0);
        int t = l48Var2.t();
        int t2 = l48Var2.t();
        int s = l48Var2.s();
        l48Var2.s();
        int t3 = l48Var2.t();
        int t4 = l48Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            bd3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                l48 l48Var3 = new l48(bArr);
                l48Var3.t();
                int t5 = l48Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw o48.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = l48Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw o48.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = l48Var3.t();
                byte[] bArr3 = new byte[14];
                l48Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, qqd.a) && !Arrays.equals(bArr3, qqd.b)) {
                    throw o48.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                bd3Var4.l((int) (bd3Var4.e() - bd3Var4.d), false);
                xu9 xu9Var = new xu9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new i4d(this.a, this.b, xu9Var);
                } else if (i == 6) {
                    this.e = new k4d(this.a, this.b, xu9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new k4d(this.a, this.b, xu9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = wjc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw o48.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new k4d(this.a, this.b, xu9Var, "audio/raw", i3);
                        }
                    }
                    F = wjc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = wjc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        bd3Var4.l((int) (bd3Var4.e() - bd3Var4.d), false);
        xu9 xu9Var2 = new xu9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return qqd.a((bd3) fa4Var);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        j4d j4dVar = this.e;
        if (j4dVar != null) {
            j4dVar.b(j2);
        }
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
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
