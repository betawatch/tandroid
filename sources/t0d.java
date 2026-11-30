// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t0d implements p84 {
    public r84 a;
    public v5c b;
    public byte c;
    public long d;
    public r0d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = egc.a;
        byte b = this.c;
        if (b == 0) {
            u0f.p(((ob3) q84Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((ob3) q84Var).m(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            ob3 ob3Var = (ob3) q84Var;
            if (!wmd.a(ob3Var)) {
                throw l18.a("Unsupported or unrecognized wav file type.", null);
            }
            ob3Var.m((int) (ob3Var.e() - ob3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            i18 i18Var = new i18(8);
            u0d a = u0d.a((ob3) q84Var, i18Var);
            if (a.a != 1685272116) {
                ((ob3) q84Var).f = 0;
            } else {
                ob3 ob3Var2 = (ob3) q84Var;
                ob3Var2.a(8, false);
                i18Var.N(0);
                ob3Var2.d(i18Var.a, 0, 8, false);
                j = i18Var.p();
                ob3Var2.m(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    llb.c();
                    return 0;
                }
                u0f.p(this.g != -1);
                long j2 = this.g - ((ob3) q84Var).d;
                r0d r0dVar = this.e;
                r0dVar.getClass();
                return r0dVar.a((ob3) q84Var, j2) ? -1 : 0;
            }
            ((ob3) q84Var).f = 0;
            ob3 ob3Var3 = (ob3) q84Var;
            u0d b2 = wmd.b(1684108385, ob3Var3, new i18(8));
            ob3Var3.m(8, false);
            Pair create = Pair.create(Long.valueOf(ob3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = ob3Var3.c;
            if (j5 != -1 && j4 > j5) {
                xjd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            r0d r0dVar2 = this.e;
            r0dVar2.getClass();
            r0dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        i18 i18Var2 = new i18(16);
        long j6 = wmd.b(1718449184, (ob3) q84Var, i18Var2).b;
        u0f.p(j6 >= 16);
        ob3 ob3Var4 = (ob3) q84Var;
        ob3Var4.d(i18Var2.a, 0, 16, false);
        i18Var2.N(0);
        int t = i18Var2.t();
        int t2 = i18Var2.t();
        int s = i18Var2.s();
        i18Var2.s();
        int t3 = i18Var2.t();
        int t4 = i18Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            ob3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                i18 i18Var3 = new i18(bArr);
                i18Var3.t();
                int t5 = i18Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw l18.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = i18Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw l18.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = i18Var3.t();
                byte[] bArr3 = new byte[14];
                i18Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, wmd.a) && !Arrays.equals(bArr3, wmd.b)) {
                    throw l18.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                ob3Var4.m((int) (ob3Var4.e() - ob3Var4.d), false);
                yr9 yr9Var = new yr9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new q0d(this.a, this.b, yr9Var);
                } else if (i == 6) {
                    this.e = new s0d(this.a, this.b, yr9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new s0d(this.a, this.b, yr9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = egc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw l18.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new s0d(this.a, this.b, yr9Var, "audio/raw", i3);
                        }
                    }
                    F = egc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = egc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        ob3Var4.m((int) (ob3Var4.e() - ob3Var4.d), false);
        yr9 yr9Var2 = new yr9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        return wmd.a((ob3) q84Var);
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        r0d r0dVar = this.e;
        if (r0dVar != null) {
            r0dVar.b(j2);
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.a = r84Var;
        this.b = r84Var.e0(0, 1);
        r84Var.C();
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
