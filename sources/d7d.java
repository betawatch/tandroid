// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d7d implements e7d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, rv7.r1, rv7.C1, rv7.N1, rv7.Y1, rv7.m2, rv7.C2, rv7.T2, rv7.m3, rv7.G3, rv7.b4, rv7.B4, rv7.d5, rv7.H5, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final db4 a;
    public final dcc b;
    public final ex9 c;
    public final int d;
    public final byte[] e;
    public final s68 f;
    public final int g;
    public final hs4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public d7d(db4 db4Var, dcc dccVar, ex9 ex9Var) {
        this.a = db4Var;
        this.b = dccVar;
        this.c = ex9Var;
        int i = ex9Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        s68 s68Var = new s68((byte[]) ex9Var.f);
        s68Var.t();
        int t = s68Var.t();
        this.d = t;
        int i2 = ex9Var.a;
        int i3 = ex9Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (ex9Var.d * i2)) + 1;
        if (t != i4) {
            throw v68.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = nmc.g(max, t);
        this.e = new byte[g * i3];
        this.f = new s68((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        gs4 gs4Var = new gs4();
        gs4Var.s = tm7.n("audio/raw");
        gs4Var.i = i5;
        gs4Var.j = i5;
        gs4Var.t = (max << 1) * i2;
        gs4Var.M = i2;
        int i6 = ex9Var.e;
        gs4Var.N = i6 == 0 ? -1 : i6 << 2;
        gs4Var.O = i;
        gs4Var.P = 2;
        this.h = new hs4(gs4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r9 = true;
     */
    @Override // e7d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(yd3 yd3Var, long j) {
        boolean z;
        byte[] bArr;
        int i;
        s68 s68Var;
        int i2;
        int i3 = this.k;
        ex9 ex9Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (ex9Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = nmc.g(i5 - i4, i6);
        int i7 = ex9Var.c;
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
                    s68Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = ex9Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = s68Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & rv7.d4);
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
                                i16 = nmc.i(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & rv7.d4);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = nmc.i(min + m[i22], 0, 88);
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
                int i25 = ((i6 * i24) << 1) * ex9Var.a;
                s68Var.N(0);
                s68Var.M(i25);
                this.i -= i24 * i7;
                int i26 = s68Var.c;
                this.b.e(i26, s68Var);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (ex9Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (ex9Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;
    }

    @Override // e7d
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // e7d
    public final void c(int i, long j) {
        i7d i7dVar = new i7d(this.c, this.d, i, j);
        this.a.w0(i7dVar);
        hs4 hs4Var = this.h;
        dcc dccVar = this.b;
        dccVar.g(hs4Var);
        dccVar.d(i7dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ex9 ex9Var = this.c;
        long j3 = ex9Var.b;
        String str = nmc.a;
        long b0 = j + nmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ex9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
