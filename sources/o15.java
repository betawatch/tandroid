// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o15 {
    public int a;
    public int b;
    public int c;
    public int d;
    public Serializable e;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, long[]] */
    public o15(int i) {
        nif.f(i >= 0 && i <= 1073741824);
        i = i == 0 ? 1 : i;
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.a = 0;
        this.b = -1;
        this.c = 0;
        this.e = new long[i];
        this.d = i - 1;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [int[], java.io.Serializable] */
    public final void a(int i, int i2, int i3) {
        if (i == 0) {
            this.b += i3;
        } else if (i == 1) {
            this.c += i3;
        } else if (i == 2) {
            this.d += i3;
        }
        int i4 = this.a;
        if (i4 > 0) {
            int i5 = (i4 - 1) * 3;
            int[] iArr = (int[]) this.e;
            if (iArr[i5] == i) {
                int i6 = i5 + 1;
                if (i != 0) {
                    int i7 = iArr[i6];
                    int i8 = i5 + 2;
                    int i9 = iArr[i8];
                    if (i7 + i9 == i2) {
                        iArr[i8] = i9 + i3;
                        return;
                    }
                } else if (iArr[i6] == i2) {
                    int i10 = i5 + 2;
                    iArr[i10] = iArr[i10] + i3;
                    return;
                }
            }
        }
        int i11 = (i4 + 1) * 3;
        int[] iArr2 = (int[]) this.e;
        int length = iArr2.length;
        int[] iArr3 = iArr2;
        if (i11 > length) {
            ?? copyOf = Arrays.copyOf(iArr2, iArr2.length << 1);
            this.e = copyOf;
            iArr3 = copyOf;
        }
        int i12 = this.a;
        int i13 = i12 * 3;
        iArr3[i13] = i;
        iArr3[i13 + 1] = i2;
        iArr3[i13 + 2] = i3;
        this.a = i12 + 1;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Serializable, java.lang.Object, long[]] */
    public final void b(long j) {
        int i = this.c;
        long[] jArr = (long[]) this.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                wzb.a();
                return;
            }
            ?? r2 = new long[length];
            int length2 = jArr.length;
            int i2 = this.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r2, 0, i3);
            System.arraycopy((long[]) this.e, 0, r2, i3, i2);
            this.a = 0;
            int i4 = this.c;
            this.b = i4 - 1;
            this.e = r2;
            this.d = length - 1;
            i = i4;
            jArr = r2;
        }
        int i5 = (this.b + 1) & this.d;
        this.b = i5;
        jArr[i5] = j;
        this.c = i + 1;
    }

    public final void c() {
        int i;
        int i2 = this.c;
        nif.q(i2 >= 0 && (i2 < (i = this.a) || (i2 == i && this.d == 0)));
    }

    public final boolean d(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.d + i) - (i3 << 3);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 > this.a) {
                break;
            }
            if (l(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.a;
        return i4 < i6 || (i4 == i6 && i5 == 0);
    }

    public final boolean e() {
        int i = this.c;
        int i2 = this.d;
        int i3 = 0;
        while (this.c < this.a && !g()) {
            i3++;
        }
        boolean z = this.c == this.a;
        this.c = i;
        this.d = i2;
        return !z && d((i3 << 1) + 1);
    }

    public final long f() {
        if (this.c != 0) {
            return ((long[]) this.e)[this.a];
        }
        wd5.o();
        return 0L;
    }

    public final boolean g() {
        boolean z = (((byte[]) this.e)[this.c] & (128 >> this.d)) != 0;
        m();
        return z;
    }

    public final int h(int i) {
        int i2;
        this.d += i;
        int i3 = 0;
        while (true) {
            i2 = this.d;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.d = i4;
            byte[] bArr = (byte[]) this.e;
            int i5 = this.c;
            i3 |= (bArr[i5] & 255) << i4;
            if (!l(i5 + 1)) {
                r3 = 1;
            }
            this.c = i5 + r3;
        }
        byte[] bArr2 = (byte[]) this.e;
        int i6 = this.c;
        int i7 = (i3 | ((bArr2[i6] & 255) >> (8 - i2))) & ((-1) >>> (32 - i));
        if (i2 == 8) {
            this.d = 0;
            this.c = i6 + (l(i6 + 1) ? 2 : 1);
        }
        c();
        return i7;
    }

    public final int i() {
        int i = 0;
        while (!g()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? h(i) : 0);
    }

    public final int j() {
        int i = i();
        return ((i + 1) / 2) * (i % 2 == 0 ? -1 : 1);
    }

    public final long k() {
        int i = this.c;
        if (i == 0) {
            wd5.o();
            return 0L;
        }
        long[] jArr = (long[]) this.e;
        int i2 = this.a;
        long j = jArr[i2];
        this.a = (i2 + 1) & this.d;
        this.c = i - 1;
        return j;
    }

    public final boolean l(int i) {
        int i2 = i - 2;
        if (this.b > i2 || i >= this.a) {
            return false;
        }
        byte[] bArr = (byte[]) this.e;
        return bArr[i] == 3 && bArr[i2] == 0 && bArr[i - 1] == 0;
    }

    public final void m() {
        int i = this.d + 1;
        this.d = i;
        if (i == 8) {
            this.d = 0;
            int i2 = this.c;
            this.c = i2 + (l(i2 + 1) ? 2 : 1);
        }
        c();
    }

    public final void n(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.c = i4;
        int i5 = (i - (i3 << 3)) + this.d;
        this.d = i5;
        if (i5 > 7) {
            this.c = i4 + 1;
            this.d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.c) {
                c();
                return;
            } else if (l(i2)) {
                this.c++;
                i2 += 2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o15(byte[] bArr, int i, int i2) {
        this.e = bArr;
        this.b = i;
        this.c = i;
        this.a = i2;
        this.d = 0;
        c();
    }
}
