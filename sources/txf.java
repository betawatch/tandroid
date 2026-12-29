// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class txf implements xb4 {
    public zb4 a;
    public e0f b;
    public byte c;
    public long d;
    public rxf e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = lbf.a;
        byte b = this.c;
        if (b == 0) {
            wyh.q(((td3) yb4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((td3) yb4Var).h(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            td3 td3Var = (td3) yb4Var;
            if (!rjg.a(td3Var)) {
                throw u88.a("Unsupported or unrecognized wav file type.", null);
            }
            td3Var.h((int) (td3Var.l() - td3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            r88 r88Var = new r88(8);
            uxf a = uxf.a((td3) yb4Var, r88Var);
            if (a.a != 1685272116) {
                ((td3) yb4Var).f = 0;
            } else {
                td3 td3Var2 = (td3) yb4Var;
                td3Var2.a(8, false);
                r88Var.N(0);
                td3Var2.i(r88Var.a, 0, 8, false);
                j = r88Var.p();
                td3Var2.h(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    rfe.a();
                    return 0;
                }
                wyh.q(this.g != -1);
                long j2 = this.g - ((td3) yb4Var).d;
                rxf rxfVar = this.e;
                rxfVar.getClass();
                return rxfVar.a((td3) yb4Var, j2) ? -1 : 0;
            }
            ((td3) yb4Var).f = 0;
            td3 td3Var3 = (td3) yb4Var;
            uxf b2 = rjg.b(1684108385, td3Var3, new r88(8));
            td3Var3.h(8, false);
            Pair create = Pair.create(Long.valueOf(td3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = td3Var3.c;
            if (j5 != -1 && j4 > j5) {
                tgg.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            rxf rxfVar2 = this.e;
            rxfVar2.getClass();
            rxfVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        r88 r88Var2 = new r88(16);
        long j6 = rjg.b(1718449184, (td3) yb4Var, r88Var2).b;
        wyh.q(j6 >= 16);
        td3 td3Var4 = (td3) yb4Var;
        td3Var4.i(r88Var2.a, 0, 16, false);
        r88Var2.N(0);
        int t = r88Var2.t();
        int t2 = r88Var2.t();
        int s = r88Var2.s();
        r88Var2.s();
        int t3 = r88Var2.t();
        int t4 = r88Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            td3Var4.i(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                r88 r88Var3 = new r88(bArr);
                r88Var3.t();
                int t5 = r88Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw u88.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = r88Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw u88.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = r88Var3.t();
                byte[] bArr2 = new byte[14];
                r88Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, rjg.a) && !Arrays.equals(bArr2, rjg.b)) {
                    throw u88.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                td3Var4.h((int) (td3Var4.l() - td3Var4.d), false);
                wn2 wn2Var = new wn2();
                wn2Var.a = t2;
                wn2Var.b = s;
                wn2Var.c = t3;
                wn2Var.d = t4;
                wn2Var.e = bArr;
                wn2Var.f = i;
                if (i2 != 17) {
                    this.e = new qxf(this.a, this.b, wn2Var);
                } else if (i2 == 6) {
                    this.e = new sxf(this.a, this.b, wn2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new sxf(this.a, this.b, wn2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = lbf.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw u88.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new sxf(this.a, this.b, wn2Var, "audio/raw", i3);
                        }
                    }
                    H = lbf.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = lbf.b;
        }
        i = 0;
        i2 = t;
        td3Var4.h((int) (td3Var4.l() - td3Var4.d), false);
        wn2 wn2Var2 = new wn2();
        wn2Var2.a = t2;
        wn2Var2.b = s;
        wn2Var2.c = t3;
        wn2Var2.d = t4;
        wn2Var2.e = bArr;
        wn2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        return rjg.a((td3) yb4Var);
    }

    @Override // xb4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        rxf rxfVar = this.e;
        if (rxfVar != null) {
            rxfVar.b(j2);
        }
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.a = zb4Var;
        this.b = zb4Var.Z0(0, 1);
        zb4Var.z0();
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
