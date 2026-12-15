// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gab {
    public static final gab f = new gab(j4c.b, 0, 0, 0);
    public final int a;
    public final j4c b;
    public final int c;
    public final int d;
    public final byte e;

    public gab(j4c j4cVar, int i, int i2, int i3) {
        this.b = j4cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final gab a(int i) {
        j4c j4cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = nm5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            j4cVar.getClass();
            i3 += i6;
            j4cVar = new zva(j4cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        gab gabVar = new gab(j4cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? gabVar.b(i + 1) : gabVar;
    }

    public final gab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        j4c j4cVar = this.b;
        j4cVar.getClass();
        return new gab(new zj0(j4cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(gab gabVar) {
        int i = this.d + (nm5.b[this.a][gabVar.a] >> 16);
        int i2 = gabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += gabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= gabVar.d;
    }

    public final gab d(int i, int i2) {
        int i3 = this.d;
        j4c j4cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = nm5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            j4cVar.getClass();
            i3 += i7;
            j4cVar = new zva(j4cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        j4cVar.getClass();
        return new gab(new zva(j4cVar, i2, i8), i, 0, i3 + i8);
    }

    public final gab e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = nm5.d[i3][i];
        j4c j4cVar = this.b;
        j4cVar.getClass();
        return new gab(new zva(new zva(j4cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", nm5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
