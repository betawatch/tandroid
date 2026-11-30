// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b4b {
    public static final b4b f = new b4b(vxb.b, 0, 0, 0);
    public final int a;
    public final vxb b;
    public final int c;
    public final int d;
    public final byte e;

    public b4b(vxb vxbVar, int i, int i2, int i3) {
        this.b = vxbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final b4b a(int i) {
        vxb vxbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = di5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            vxbVar.getClass();
            i3 += i6;
            vxbVar = new ypa(vxbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        b4b b4bVar = new b4b(vxbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? b4bVar.b(i + 1) : b4bVar;
    }

    public final b4b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        vxb vxbVar = this.b;
        vxbVar.getClass();
        return new b4b(new pi0(vxbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(b4b b4bVar) {
        int i = this.d + (di5.b[this.a][b4bVar.a] >> 16);
        int i2 = b4bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += b4bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= b4bVar.d;
    }

    public final b4b d(int i, int i2) {
        int i3 = this.d;
        vxb vxbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = di5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            vxbVar.getClass();
            i3 += i7;
            vxbVar = new ypa(vxbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        vxbVar.getClass();
        return new b4b(new ypa(vxbVar, i2, i8), i, 0, i3 + i8);
    }

    public final b4b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = di5.d[i3][i];
        vxb vxbVar = this.b;
        vxbVar.getClass();
        return new b4b(new ypa(new ypa(vxbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", di5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
