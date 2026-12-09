// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k5d implements l5d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, dv7.r1, dv7.C1, dv7.N1, dv7.Y1, dv7.m2, dv7.C2, dv7.T2, dv7.m3, dv7.G3, dv7.b4, dv7.B4, dv7.d5, dv7.H5, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final oa4 a;
    public final jac b;
    public final ew9 c;
    public final int d;
    public final byte[] e;
    public final z58 f;
    public final int g;
    public final ur4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public k5d(oa4 oa4Var, jac jacVar, ew9 ew9Var) {
        this.a = oa4Var;
        this.b = jacVar;
        this.c = ew9Var;
        int i = ew9Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        z58 z58Var = new z58((byte[]) ew9Var.f);
        z58Var.t();
        int t = z58Var.t();
        this.d = t;
        int i2 = ew9Var.a;
        int i3 = ew9Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (ew9Var.d * i2)) + 1;
        if (t != i4) {
            throw c68.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = wkc.g(max, t);
        this.e = new byte[g * i3];
        this.f = new z58((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        tr4 tr4Var = new tr4();
        tr4Var.s = gm7.n("audio/raw");
        tr4Var.i = i5;
        tr4Var.j = i5;
        tr4Var.t = (max << 1) * i2;
        tr4Var.M = i2;
        int i6 = ew9Var.e;
        tr4Var.N = i6 == 0 ? -1 : i6 << 2;
        tr4Var.O = i;
        tr4Var.P = 2;
        this.h = new ur4(tr4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r9 = true;
     */
    @Override // l5d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(md3 md3Var, long j) {
        boolean z;
        byte[] bArr;
        int i;
        z58 z58Var;
        int i2;
        int i3 = this.k;
        ew9 ew9Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (ew9Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = wkc.g(i5 - i4, i6);
        int i7 = ew9Var.c;
        int i8 = g * i7;
        if (j != 0) {
            z = false;
            while (true) {
                bArr = this.e;
                if (z || (i2 = this.i) >= i8) {
                    break;
                }
                int read = md3Var.read(bArr, this.i, (int) Math.min(i8 - i2, j));
                if (read != -1) {
                    this.i += read;
                }
            }
            int i9 = this.i / i7;
            if (i9 > 0) {
                int i10 = 0;
                while (true) {
                    z58Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = ew9Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = z58Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & dv7.d4);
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
                                i16 = wkc.i(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & dv7.d4);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = wkc.i(min + m[i22], 0, 88);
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
                int i25 = ((i6 * i24) << 1) * ew9Var.a;
                z58Var.N(0);
                z58Var.M(i25);
                this.i -= i24 * i7;
                int i26 = z58Var.c;
                this.b.e(i26, z58Var);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (ew9Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (ew9Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;
    }

    @Override // l5d
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // l5d
    public final void c(int i, long j) {
        p5d p5dVar = new p5d(this.c, this.d, i, j);
        this.a.x0(p5dVar);
        ur4 ur4Var = this.h;
        jac jacVar = this.b;
        jacVar.g(ur4Var);
        jacVar.d(p5dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ew9 ew9Var = this.c;
        long j3 = ew9Var.b;
        String str = wkc.a;
        long b0 = j + wkc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ew9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
