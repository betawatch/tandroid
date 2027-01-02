// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i5g implements e84 {
    public g84 a;
    public p8f b;
    public byte c;
    public long d;
    public g5g e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = ojf.a;
        byte b = this.c;
        if (b == 0) {
            d7i.q(((ab3) f84Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((ab3) f84Var).h(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            ab3 ab3Var = (ab3) f84Var;
            if (!drg.a(ab3Var)) {
                throw u18.a("Unsupported or unrecognized wav file type.", null);
            }
            ab3Var.h((int) (ab3Var.k() - ab3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            r18 r18Var = new r18(8);
            j5g a = j5g.a((ab3) f84Var, r18Var);
            if (a.a != 1685272116) {
                ((ab3) f84Var).f = 0;
            } else {
                ab3 ab3Var2 = (ab3) f84Var;
                ab3Var2.a(8, false);
                r18Var.N(0);
                ab3Var2.j(r18Var.a, 0, 8, false);
                j = r18Var.p();
                ab3Var2.h(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    fce.a();
                    return 0;
                }
                d7i.q(this.g != -1);
                long j2 = this.g - ((ab3) f84Var).d;
                g5g g5gVar = this.e;
                g5gVar.getClass();
                return g5gVar.a((ab3) f84Var, j2) ? -1 : 0;
            }
            ((ab3) f84Var).f = 0;
            ab3 ab3Var3 = (ab3) f84Var;
            j5g b2 = drg.b(1684108385, ab3Var3, new r18(8));
            ab3Var3.h(8, false);
            Pair create = Pair.create(Long.valueOf(ab3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = ab3Var3.c;
            if (j5 != -1 && j4 > j5) {
                dog.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            g5g g5gVar2 = this.e;
            g5gVar2.getClass();
            g5gVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        r18 r18Var2 = new r18(16);
        long j6 = drg.b(1718449184, (ab3) f84Var, r18Var2).b;
        d7i.q(j6 >= 16);
        ab3 ab3Var4 = (ab3) f84Var;
        ab3Var4.j(r18Var2.a, 0, 16, false);
        r18Var2.N(0);
        int t = r18Var2.t();
        int t2 = r18Var2.t();
        int s = r18Var2.s();
        r18Var2.s();
        int t3 = r18Var2.t();
        int t4 = r18Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            ab3Var4.j(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                r18 r18Var3 = new r18(bArr);
                r18Var3.t();
                int t5 = r18Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw u18.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = r18Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw u18.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = r18Var3.t();
                byte[] bArr2 = new byte[14];
                r18Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, drg.a) && !Arrays.equals(bArr2, drg.b)) {
                    throw u18.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                ab3Var4.h((int) (ab3Var4.k() - ab3Var4.d), false);
                ml2 ml2Var = new ml2();
                ml2Var.a = t2;
                ml2Var.b = s;
                ml2Var.c = t3;
                ml2Var.d = t4;
                ml2Var.e = bArr;
                ml2Var.f = i;
                if (i2 != 17) {
                    this.e = new f5g(this.a, this.b, ml2Var);
                } else if (i2 == 6) {
                    this.e = new h5g(this.a, this.b, ml2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new h5g(this.a, this.b, ml2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = ojf.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw u18.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new h5g(this.a, this.b, ml2Var, "audio/raw", i3);
                        }
                    }
                    H = ojf.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = ojf.b;
        }
        i = 0;
        i2 = t;
        ab3Var4.h((int) (ab3Var4.k() - ab3Var4.d), false);
        ml2 ml2Var2 = new ml2();
        ml2Var2.a = t2;
        ml2Var2.b = s;
        ml2Var2.c = t3;
        ml2Var2.d = t4;
        ml2Var2.e = bArr;
        ml2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        return drg.a((ab3) f84Var);
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        g5g g5gVar = this.e;
        if (g5gVar != null) {
            g5gVar.b(j2);
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.a = g84Var;
        this.b = g84Var.D1(0, 1);
        g84Var.J0();
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
