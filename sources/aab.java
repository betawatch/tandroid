// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aab {
    public static final aab f = new aab(y3c.b, 0, 0, 0);
    public final int a;
    public final y3c b;
    public final int c;
    public final int d;
    public final byte e;

    public aab(y3c y3cVar, int i, int i2, int i3) {
        this.b = y3cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final aab a(int i) {
        y3c y3cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = im5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            y3cVar.getClass();
            i3 += i6;
            y3cVar = new tva(y3cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        aab aabVar = new aab(y3cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? aabVar.b(i + 1) : aabVar;
    }

    public final aab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        y3c y3cVar = this.b;
        y3cVar.getClass();
        return new aab(new zj0(y3cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(aab aabVar) {
        int i = this.d + (im5.b[this.a][aabVar.a] >> 16);
        int i2 = aabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += aabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= aabVar.d;
    }

    public final aab d(int i, int i2) {
        int i3 = this.d;
        y3c y3cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = im5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            y3cVar.getClass();
            i3 += i7;
            y3cVar = new tva(y3cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        y3cVar.getClass();
        return new aab(new tva(y3cVar, i2, i8), i, 0, i3 + i8);
    }

    public final aab e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = im5.d[i3][i];
        y3c y3cVar = this.b;
        y3cVar.getClass();
        return new aab(new tva(new tva(y3cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", im5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
