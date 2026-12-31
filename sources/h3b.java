// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h3b {
    public static final h3b f = new h3b(y0f.b, 0, 0, 0);
    public final int a;
    public final y0f b;
    public final int c;
    public final int d;
    public final byte e;

    public h3b(y0f y0fVar, int i, int i2, int i3) {
        this.b = y0fVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final h3b a(int i) {
        y0f y0fVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = mj5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            y0fVar.getClass();
            i3 += i6;
            y0fVar = new lpa(y0fVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        h3b h3bVar = new h3b(y0fVar, i2, i9, i3 + i8);
        return i9 == 2078 ? h3bVar.b(i + 1) : h3bVar;
    }

    public final h3b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        y0f y0fVar = this.b;
        y0fVar.getClass();
        return new h3b(new hk0(y0fVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(h3b h3bVar) {
        int i = this.d + (mj5.b[this.a][h3bVar.a] >> 16);
        int i2 = h3bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += h3bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= h3bVar.d;
    }

    public final h3b d(int i, int i2) {
        int i3 = this.d;
        y0f y0fVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = mj5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            y0fVar.getClass();
            i3 += i7;
            y0fVar = new lpa(y0fVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        y0fVar.getClass();
        return new h3b(new lpa(y0fVar, i2, i8), i, 0, i3 + i8);
    }

    public final h3b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = mj5.d[i3][i];
        y0f y0fVar = this.b;
        y0fVar.getClass();
        return new h3b(new lpa(new lpa(y0fVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", mj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
