// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f5b {
    public static final f5b f = new f5b(bzb.b, 0, 0, 0);
    public final int a;
    public final bzb b;
    public final int c;
    public final int d;
    public final byte e;

    public f5b(bzb bzbVar, int i, int i2, int i3) {
        this.b = bzbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final f5b a(int i) {
        bzb bzbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = bj5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            bzbVar.getClass();
            i3 += i6;
            bzbVar = new era(bzbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        f5b f5bVar = new f5b(bzbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? f5bVar.b(i + 1) : f5bVar;
    }

    public final f5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        bzb bzbVar = this.b;
        bzbVar.getClass();
        return new f5b(new aj0(bzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(f5b f5bVar) {
        int i = this.d + (bj5.b[this.a][f5bVar.a] >> 16);
        int i2 = f5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += f5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= f5bVar.d;
    }

    public final f5b d(int i, int i2) {
        int i3 = this.d;
        bzb bzbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = bj5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            bzbVar.getClass();
            i3 += i7;
            bzbVar = new era(bzbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        bzbVar.getClass();
        return new f5b(new era(bzbVar, i2, i8), i, 0, i3 + i8);
    }

    public final f5b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = bj5.d[i3][i];
        bzb bzbVar = this.b;
        bzbVar.getClass();
        return new f5b(new era(new era(bzbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", bj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
