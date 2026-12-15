// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class h7d implements i7d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, uv7.r1, uv7.C1, uv7.N1, uv7.Y1, uv7.m2, uv7.C2, uv7.T2, uv7.m3, uv7.G3, uv7.b4, uv7.B4, uv7.d5, uv7.H5, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final eb4 a;
    public final hcc b;
    public final hx9 c;
    public final int d;
    public final byte[] e;
    public final v68 f;
    public final int g;
    public final is4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public h7d(eb4 eb4Var, hcc hccVar, hx9 hx9Var) {
        this.a = eb4Var;
        this.b = hccVar;
        this.c = hx9Var;
        int i = hx9Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        v68 v68Var = new v68((byte[]) hx9Var.f);
        v68Var.t();
        int t = v68Var.t();
        this.d = t;
        int i2 = hx9Var.a;
        int i3 = hx9Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (hx9Var.d * i2)) + 1;
        if (t != i4) {
            throw y68.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = smc.g(max, t);
        this.e = new byte[g * i3];
        this.f = new v68((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        hs4 hs4Var = new hs4();
        hs4Var.s = wm7.n("audio/raw");
        hs4Var.i = i5;
        hs4Var.j = i5;
        hs4Var.t = (max << 1) * i2;
        hs4Var.M = i2;
        int i6 = hx9Var.e;
        hs4Var.N = i6 == 0 ? -1 : i6 << 2;
        hs4Var.O = i;
        hs4Var.P = 2;
        this.h = new is4(hs4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r9 = true;
     */
    @Override // i7d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(yd3 yd3Var, long j) {
        boolean z;
        byte[] bArr;
        int i;
        v68 v68Var;
        int i2;
        int i3 = this.k;
        hx9 hx9Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (hx9Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = smc.g(i5 - i4, i6);
        int i7 = hx9Var.c;
        int i8 = g * i7;
        if (j != 0) {
            z = false;
            while (true) {
                bArr = this.e;
                if (z || (i2 = this.i) >= i8) {
                    break;
                }
                int read = yd3Var.read(bArr, this.i, (int) Math.min(i8 - i2, j));
                if (read != -1) {
                    this.i += read;
                }
            }
            int i9 = this.i / i7;
            if (i9 > 0) {
                int i10 = 0;
                while (true) {
                    v68Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = hx9Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = v68Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & uv7.d4);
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
                                i16 = smc.i(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & uv7.d4);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = smc.i(min + m[i22], 0, 88);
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
                int i25 = ((i6 * i24) << 1) * hx9Var.a;
                v68Var.N(0);
                v68Var.M(i25);
                this.i -= i24 * i7;
                int i26 = v68Var.c;
                this.b.e(i26, v68Var);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (hx9Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (hx9Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;
    }

    @Override // i7d
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // i7d
    public final void c(int i, long j) {
        m7d m7dVar = new m7d(this.c, this.d, i, j);
        this.a.w0(m7dVar);
        is4 is4Var = this.h;
        hcc hccVar = this.b;
        hccVar.g(is4Var);
        hccVar.d(m7dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        hx9 hx9Var = this.c;
        long j3 = hx9Var.b;
        String str = smc.a;
        long b0 = j + smc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * hx9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
