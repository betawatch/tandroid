// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v2b {
    public static final v2b f = new v2b(owb.b, 0, 0, 0);
    public final int a;
    public final owb b;
    public final int c;
    public final int d;
    public final byte e;

    public v2b(owb owbVar, int i, int i2, int i3) {
        this.b = owbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final v2b a(int i) {
        owb owbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = zg5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            owbVar.getClass();
            i3 += i6;
            owbVar = new roa(owbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        v2b v2bVar = new v2b(owbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? v2bVar.b(i + 1) : v2bVar;
    }

    public final v2b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        owb owbVar = this.b;
        owbVar.getClass();
        return new v2b(new pi0(owbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(v2b v2bVar) {
        int i = this.d + (zg5.b[this.a][v2bVar.a] >> 16);
        int i2 = v2bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += v2bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= v2bVar.d;
    }

    public final v2b d(int i, int i2) {
        int i3 = this.d;
        owb owbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = zg5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            owbVar.getClass();
            i3 += i7;
            owbVar = new roa(owbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        owbVar.getClass();
        return new v2b(new roa(owbVar, i2, i8), i, 0, i3 + i8);
    }

    public final v2b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = zg5.d[i3][i];
        owb owbVar = this.b;
        owbVar.getClass();
        return new v2b(new roa(new roa(owbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", zg5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
