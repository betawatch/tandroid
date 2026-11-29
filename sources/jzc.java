// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jzc implements kzc {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, op7.r1, op7.C1, op7.N1, op7.Y1, op7.m2, op7.C2, op7.T2, op7.m3, op7.F3, op7.b4, op7.B4, op7.d5, op7.H5, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final j94 a;
    public final y4c b;
    public final ar9 c;
    public final int d;
    public final byte[] e;
    public final n08 f;
    public final int g;
    public final np4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public jzc(j94 j94Var, y4c y4cVar, ar9 ar9Var) {
        this.a = j94Var;
        this.b = y4cVar;
        this.c = ar9Var;
        int i = ar9Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        n08 n08Var = new n08((byte[]) ar9Var.f);
        n08Var.t();
        int t = n08Var.t();
        this.d = t;
        int i2 = ar9Var.a;
        int i3 = ar9Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (ar9Var.d * i2)) + 1;
        if (t != i4) {
            throw q08.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = ifc.g(max, t);
        this.e = new byte[g * i3];
        this.f = new n08((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        mp4 mp4Var = new mp4();
        mp4Var.s = hi7.n("audio/raw");
        mp4Var.i = i5;
        mp4Var.j = i5;
        mp4Var.t = (max << 1) * i2;
        mp4Var.M = i2;
        int i6 = ar9Var.e;
        mp4Var.N = i6 == 0 ? -1 : i6 << 2;
        mp4Var.O = i;
        mp4Var.P = 2;
        this.h = new np4(mp4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r9 = true;
     */
    @Override // kzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(kc3 kc3Var, long j) {
        boolean z;
        byte[] bArr;
        int i;
        n08 n08Var;
        int i2;
        int i3 = this.k;
        ar9 ar9Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (ar9Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = ifc.g(i5 - i4, i6);
        int i7 = ar9Var.c;
        int i8 = g * i7;
        if (j != 0) {
            z = false;
            while (true) {
                bArr = this.e;
                if (z || (i2 = this.i) >= i8) {
                    break;
                }
                int read = kc3Var.read(bArr, this.i, (int) Math.min(i8 - i2, j));
                if (read != -1) {
                    this.i += read;
                }
            }
            int i9 = this.i / i7;
            if (i9 > 0) {
                int i10 = 0;
                while (true) {
                    n08Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = ar9Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = n08Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & op7.d4);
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
                                i16 = ifc.i(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & op7.d4);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = ifc.i(min + m[i22], 0, 88);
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
                int i25 = ((i6 * i24) << 1) * ar9Var.a;
                n08Var.N(0);
                n08Var.M(i25);
                this.i -= i24 * i7;
                int i26 = n08Var.c;
                this.b.e(i26, n08Var);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (ar9Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (ar9Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;
    }

    @Override // kzc
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // kzc
    public final void c(int i, long j) {
        ozc ozcVar = new ozc(this.c, this.d, i, j);
        this.a.m0(ozcVar);
        np4 np4Var = this.h;
        y4c y4cVar = this.b;
        y4cVar.g(np4Var);
        y4cVar.d(ozcVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        ar9 ar9Var = this.c;
        long j3 = ar9Var.b;
        String str = ifc.a;
        long b0 = j + ifc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * ar9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
