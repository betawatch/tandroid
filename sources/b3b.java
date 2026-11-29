// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b3b {
    public static final b3b f = new b3b(ywb.b, 0, 0, 0);
    public final int a;
    public final ywb b;
    public final int c;
    public final int d;
    public final byte e;

    public b3b(ywb ywbVar, int i, int i2, int i3) {
        this.b = ywbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final b3b a(int i) {
        ywb ywbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = uh5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            ywbVar.getClass();
            i3 += i6;
            ywbVar = new zoa(ywbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        b3b b3bVar = new b3b(ywbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? b3bVar.b(i + 1) : b3bVar;
    }

    public final b3b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        ywb ywbVar = this.b;
        ywbVar.getClass();
        return new b3b(new pj0(ywbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(b3b b3bVar) {
        int i = this.d + (uh5.b[this.a][b3bVar.a] >> 16);
        int i2 = b3bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += b3bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= b3bVar.d;
    }

    public final b3b d(int i, int i2) {
        int i3 = this.d;
        ywb ywbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = uh5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            ywbVar.getClass();
            i3 += i7;
            ywbVar = new zoa(ywbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        ywbVar.getClass();
        return new b3b(new zoa(ywbVar, i2, i8), i, 0, i3 + i8);
    }

    public final b3b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = uh5.d[i3][i];
        ywb ywbVar = this.b;
        ywbVar.getClass();
        return new b3b(new zoa(new zoa(ywbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", uh5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
