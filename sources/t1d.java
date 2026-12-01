// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class t1d implements u1d {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, nr7.r1, nr7.C1, nr7.N1, nr7.Y1, nr7.m2, nr7.C2, nr7.T2, nr7.m3, nr7.F3, nr7.b4, nr7.B4, nr7.d5, nr7.H5, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final n94 a;
    public final a7c b;
    public final bt9 c;
    public final int d;
    public final byte[] e;
    public final m28 f;
    public final int g;
    public final kq4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public t1d(n94 n94Var, a7c a7cVar, bt9 bt9Var) {
        this.a = n94Var;
        this.b = a7cVar;
        this.c = bt9Var;
        int i = bt9Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        m28 m28Var = new m28((byte[]) bt9Var.f);
        m28Var.t();
        int t = m28Var.t();
        this.d = t;
        int i2 = bt9Var.a;
        int i3 = bt9Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (bt9Var.d * i2)) + 1;
        if (t != i4) {
            throw p28.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = jhc.g(max, t);
        this.e = new byte[g * i3];
        this.f = new m28((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        jq4 jq4Var = new jq4();
        jq4Var.s = pj7.n("audio/raw");
        jq4Var.i = i5;
        jq4Var.j = i5;
        jq4Var.t = (max << 1) * i2;
        jq4Var.M = i2;
        int i6 = bt9Var.e;
        jq4Var.N = i6 == 0 ? -1 : i6 << 2;
        jq4Var.O = i;
        jq4Var.P = 2;
        this.h = new kq4(jq4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r9 = true;
     */
    @Override // u1d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(ic3 ic3Var, long j) {
        boolean z;
        byte[] bArr;
        int i;
        m28 m28Var;
        int i2;
        int i3 = this.k;
        bt9 bt9Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (bt9Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = jhc.g(i5 - i4, i6);
        int i7 = bt9Var.c;
        int i8 = g * i7;
        if (j != 0) {
            z = false;
            while (true) {
                bArr = this.e;
                if (z || (i2 = this.i) >= i8) {
                    break;
                }
                int read = ic3Var.read(bArr, this.i, (int) Math.min(i8 - i2, j));
                if (read != -1) {
                    this.i += read;
                }
            }
            int i9 = this.i / i7;
            if (i9 > 0) {
                int i10 = 0;
                while (true) {
                    m28Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = bt9Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = m28Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & nr7.d4);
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
                                i16 = jhc.i(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & nr7.d4);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = jhc.i(min + m[i22], 0, 88);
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
                int i25 = ((i6 * i24) << 1) * bt9Var.a;
                m28Var.N(0);
                m28Var.M(i25);
                this.i -= i24 * i7;
                int i26 = m28Var.c;
                this.b.e(i26, m28Var);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (bt9Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (bt9Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;
    }

    @Override // u1d
    public final void b(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // u1d
    public final void c(int i, long j) {
        y1d y1dVar = new y1d(this.c, this.d, i, j);
        this.a.f0(y1dVar);
        kq4 kq4Var = this.h;
        a7c a7cVar = this.b;
        a7cVar.g(kq4Var);
        a7cVar.d(y1dVar.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        bt9 bt9Var = this.c;
        long j3 = bt9Var.b;
        String str = jhc.a;
        long b0 = j + jhc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * bt9Var.a;
        this.b.a(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
