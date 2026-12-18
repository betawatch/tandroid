// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nl0 {
    public final byte[] a;
    public int b;
    public int c;

    public nl0(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
    }

    public final int a() {
        return ((this.a.length - this.b) << 3) - this.c;
    }

    public final int b() {
        int i = this.b;
        byte[] bArr = this.a;
        int i2 = (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        this.b = i + 4;
        return i2;
    }

    public final int[] c() {
        int g = (int) g();
        int i = this.b + g;
        int[] iArr = new int[Math.max(4, g)];
        int i2 = 0;
        while (this.b < i) {
            iArr[i2] = (int) g();
            i2++;
        }
        int[] iArr2 = new int[i2];
        System.arraycopy(iArr, 0, iArr2, 0, i2);
        return iArr2;
    }

    public final int d(int i) {
        int i2 = 0;
        if (i < 1 || i > 32 || i > a()) {
            nn6.k(String.valueOf(i));
            return 0;
        }
        int i3 = this.c;
        byte[] bArr = this.a;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int min = Math.min(i, i4);
            int i5 = i4 - min;
            int i6 = (v18.d4 >> (8 - min)) << i5;
            int i7 = this.b;
            int i8 = (bArr[i7] & i6) >> i5;
            i -= min;
            int i9 = this.c + min;
            this.c = i9;
            if (i9 == 8) {
                this.c = 0;
                this.b = i7 + 1;
            }
            i2 = i8;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            int i10 = this.b;
            i2 = (i2 << 8) | (bArr[i10] & 255);
            this.b = i10 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i11 = 8 - i;
        int i12 = (i2 << i) | ((bArr[this.b] & ((v18.d4 >> i11) << i11)) >> i11);
        this.c += i;
        return i12;
    }

    public final void e(int i) {
        if (i == 0) {
            g();
            return;
        }
        if (i == 1) {
            this.b += 8;
            return;
        }
        if (i == 2) {
            this.b += (int) g();
        } else if (i == 5) {
            this.b += 4;
        } else {
            nn6.o(le9.l(i, "wire type "));
        }
    }

    public final String f() {
        int g = (int) g();
        String str = new String(this.a, this.b, g, StandardCharsets.UTF_8);
        this.b += g;
        return str;
    }

    public final long g() {
        int i = 0;
        long j = 0;
        while (true) {
            int i2 = this.b;
            if (i2 >= this.c) {
                nn6.o("truncated varint");
                return 0L;
            }
            this.b = i2 + 1;
            j |= (r5 & Byte.MAX_VALUE) << i;
            if ((this.a[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        }
    }

    public nl0(byte[] bArr) {
        this.a = bArr;
    }
}
