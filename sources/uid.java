// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uid implements vid {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, v28.r1, v28.C1, v28.N1, v28.Y1, v28.m2, v28.C2, v28.T2, v28.m3, v28.G3, v28.b4, v28.B4, v28.d5, v28.H5, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final tf4 a;
    public final llc b;
    public final qq2 c;
    public final int d;
    public final byte[] e;
    public final yd8 f;
    public final int g;
    public final gx4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public uid(tf4 tf4Var, llc llcVar, qq2 qq2Var) {
        this.a = tf4Var;
        this.b = llcVar;
        this.c = qq2Var;
        int i = qq2Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        yd8 yd8Var = new yd8((byte[]) qq2Var.e);
        yd8Var.t();
        int t = yd8Var.t();
        this.d = t;
        int i2 = qq2Var.a;
        int i3 = qq2Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (qq2Var.d * i2)) + 1;
        if (t != i4) {
            throw be8.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = swc.g(max, t);
        this.e = new byte[g * i3];
        this.f = new yd8((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("audio/raw");
        fx4Var.i = i5;
        fx4Var.j = i5;
        fx4Var.t = (max << 1) * i2;
        fx4Var.M = i2;
        int i6 = qq2Var.f;
        fx4Var.N = i6 == 0 ? -1 : i6 << 2;
        fx4Var.O = i;
        fx4Var.P = 2;
        this.h = new gx4(fx4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r9 = true;
     */
    @Override // vid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(vg3 vg3Var, long j) {
        boolean z;
        byte[] bArr;
        int i;
        yd8 yd8Var;
        int i2;
        int i3 = this.k;
        qq2 qq2Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (qq2Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = swc.g(i5 - i4, i6);
        int i7 = qq2Var.c;
        int i8 = g * i7;
        if (j != 0) {
            z = false;
            while (true) {
                bArr = this.e;
                if (z || (i2 = this.i) >= i8) {
                    break;
                }
                int read = vg3Var.read(bArr, this.i, (int) Math.min(i8 - i2, j));
                if (read != -1) {
                    this.i += read;
                }
            }
            int i9 = this.i / i7;
            if (i9 > 0) {
                int i10 = 0;
                while (true) {
                    yd8Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = qq2Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = yd8Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & v28.d4);
                            int i19 = i9;
                            bArr2[i18 + 1] = (byte) (i16 >> 8);
                            int i20 = 0;
                            while (i20 < (i15 << 1)) {
                                byte b = bArr[i14 + (((i20 / 8) * i12) << 2) + ((i20 / 2) % 4)];
                                int i21 = i20;
                                int i22 = i21 % 2 == 0 ? b & 15 : (b & 255) >> 4;
                                int i23 = ((((i22 & 7) << 1) + 1) * i17) >> 3;
                                if ((i22 & 8) != 0) {
                                    i23 = -i23;
                                }
                                i16 = swc.j(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & v28.d4);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = swc.j(min + m[i22], 0, 88);
                                i10 = i10;
                                i17 = iArr[min];
                                i20 = i21 + 1;
                            }
                            i11++;
                            i9 = i19;
                            z2 = z3;
                        }
                    }
                    i10++;
                }
                int i24 = i9;
                int i25 = ((i6 * i24) << 1) * qq2Var.a;
                yd8Var.N(0);
                yd8Var.M(i25);
                this.i -= i24 * i7;
                int i26 = yd8Var.c;
                this.b.e(i26, yd8Var);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (qq2Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (qq2Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;
    }

    @Override // vid
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // vid
    public final void c(int i, long j) {
        zid zidVar = new zid(this.c, this.d, i, j);
        this.a.z1(zidVar);
        gx4 gx4Var = this.h;
        llc llcVar = this.b;
        llcVar.g(gx4Var);
        llcVar.d(zidVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        qq2 qq2Var = this.c;
        long j3 = qq2Var.b;
        String str = swc.a;
        long g0 = j + swc.g0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * qq2Var.a;
        this.b.a(g0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
