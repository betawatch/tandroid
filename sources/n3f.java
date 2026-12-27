// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n3f implements mf4 {
    public of4 a;
    public z5e b;
    public byte c;
    public long d;
    public l3f e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = ghe.a;
        byte b = this.c;
        if (b == 0) {
            i4h.q(((pg3) nf4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((pg3) nf4Var).j(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            pg3 pg3Var = (pg3) nf4Var;
            if (!rpf.a(pg3Var)) {
                throw we8.a("Unsupported or unrecognized wav file type.", null);
            }
            pg3Var.j((int) (pg3Var.h() - pg3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            te8 te8Var = new te8(8);
            o3f a = o3f.a((pg3) nf4Var, te8Var);
            if (a.a != 1685272116) {
                ((pg3) nf4Var).f = 0;
            } else {
                pg3 pg3Var2 = (pg3) nf4Var;
                pg3Var2.a(8, false);
                te8Var.N(0);
                pg3Var2.e(te8Var.a, 0, 8, false);
                j = te8Var.p();
                pg3Var2.j(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    dld.a();
                    return 0;
                }
                i4h.q(this.g != -1);
                long j2 = this.g - ((pg3) nf4Var).d;
                l3f l3fVar = this.e;
                l3fVar.getClass();
                return l3fVar.a((pg3) nf4Var, j2) ? -1 : 0;
            }
            ((pg3) nf4Var).f = 0;
            pg3 pg3Var3 = (pg3) nf4Var;
            o3f b2 = rpf.b(1684108385, pg3Var3, new te8(8));
            pg3Var3.j(8, false);
            Pair create = Pair.create(Long.valueOf(pg3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = pg3Var3.c;
            if (j5 != -1 && j4 > j5) {
                rmf.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            l3f l3fVar2 = this.e;
            l3fVar2.getClass();
            l3fVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        te8 te8Var2 = new te8(16);
        long j6 = rpf.b(1718449184, (pg3) nf4Var, te8Var2).b;
        i4h.q(j6 >= 16);
        pg3 pg3Var4 = (pg3) nf4Var;
        pg3Var4.e(te8Var2.a, 0, 16, false);
        te8Var2.N(0);
        int t = te8Var2.t();
        int t2 = te8Var2.t();
        int s = te8Var2.s();
        te8Var2.s();
        int t3 = te8Var2.t();
        int t4 = te8Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            pg3Var4.e(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                te8 te8Var3 = new te8(bArr);
                te8Var3.t();
                int t5 = te8Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw we8.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = te8Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw we8.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = te8Var3.t();
                byte[] bArr2 = new byte[14];
                te8Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, rpf.a) && !Arrays.equals(bArr2, rpf.b)) {
                    throw we8.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                pg3Var4.j((int) (pg3Var4.h() - pg3Var4.d), false);
                kq2 kq2Var = new kq2();
                kq2Var.a = t2;
                kq2Var.b = s;
                kq2Var.c = t3;
                kq2Var.d = t4;
                kq2Var.e = bArr;
                kq2Var.f = i;
                if (i2 != 17) {
                    this.e = new k3f(this.a, this.b, kq2Var);
                } else if (i2 == 6) {
                    this.e = new m3f(this.a, this.b, kq2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new m3f(this.a, this.b, kq2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = ghe.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw we8.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new m3f(this.a, this.b, kq2Var, "audio/raw", i3);
                        }
                    }
                    H = ghe.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = ghe.b;
        }
        i = 0;
        i2 = t;
        pg3Var4.j((int) (pg3Var4.h() - pg3Var4.d), false);
        kq2 kq2Var2 = new kq2();
        kq2Var2.a = t2;
        kq2Var2.b = s;
        kq2Var2.c = t3;
        kq2Var2.d = t4;
        kq2Var2.e = bArr;
        kq2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        return rpf.a((pg3) nf4Var);
    }

    @Override // mf4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        l3f l3fVar = this.e;
        if (l3fVar != null) {
            l3fVar.b(j2);
        }
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.a = of4Var;
        this.b = of4Var.E0(0, 1);
        of4Var.S();
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
