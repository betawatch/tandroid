// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class iv4 {
    public int a;
    public int b;
    public int c;
    public int d = 0;
    public Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public iv4(byte[] bArr, int i, int i2) {
        this.e = bArr;
        this.b = i;
        this.c = i;
        this.a = i2;
        b();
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

    public final void b() {
        int i;
        int i2 = this.c;
        y1f.p(i2 >= 0 && (i2 < (i = this.a) || (i2 == i && this.d == 0)));
    }

    public final boolean c(int i) {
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
            if (j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.a;
        return i4 < i6 || (i4 == i6 && i5 == 0);
    }

    public final boolean d() {
        int i = this.c;
        int i2 = this.d;
        int i3 = 0;
        while (this.c < this.a && !e()) {
            i3++;
        }
        boolean z = this.c == this.a;
        this.c = i;
        this.d = i2;
        return !z && c((i3 << 1) + 1);
    }

    public final boolean e() {
        boolean z = (((byte[]) this.e)[this.c] & (128 >> this.d)) != 0;
        k();
        return z;
    }

    public final int f(int i) {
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
            if (!j(i5 + 1)) {
                r3 = 1;
            }
            this.c = i5 + r3;
        }
        byte[] bArr2 = (byte[]) this.e;
        int i6 = this.c;
        int i7 = (i3 | ((bArr2[i6] & 255) >> (8 - i2))) & ((-1) >>> (32 - i));
        if (i2 == 8) {
            this.d = 0;
            this.c = i6 + (j(i6 + 1) ? 2 : 1);
        }
        b();
        return i7;
    }

    public final int g() {
        int i = 0;
        while (!e()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? f(i) : 0);
    }

    public final int h() {
        int g = g();
        return ((g + 1) / 2) * (g % 2 == 0 ? -1 : 1);
    }

    public final long i() {
        int i = this.c;
        if (i == 0) {
            a95.m();
            return 0L;
        }
        long[] jArr = (long[]) this.e;
        int i2 = this.a;
        long j = jArr[i2];
        this.a = (i2 + 1) & this.d;
        this.c = i - 1;
        return j;
    }

    public final boolean j(int i) {
        int i2 = i - 2;
        if (this.b > i2 || i >= this.a) {
            return false;
        }
        byte[] bArr = (byte[]) this.e;
        return bArr[i] == 3 && bArr[i2] == 0 && bArr[i - 1] == 0;
    }

    public final void k() {
        int i = this.d + 1;
        this.d = i;
        if (i == 8) {
            this.d = 0;
            int i2 = this.c;
            this.c = i2 + (j(i2 + 1) ? 2 : 1);
        }
        b();
    }

    public final void l(int i) {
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
                b();
                return;
            } else if (j(i2)) {
                this.c++;
                i2 += 2;
            }
        }
    }
}
