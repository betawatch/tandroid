// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eab {
    public static final eab f = new eab(h4c.b, 0, 0, 0);
    public final int a;
    public final h4c b;
    public final int c;
    public final int d;
    public final byte e;

    public eab(h4c h4cVar, int i, int i2, int i3) {
        this.b = h4cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final eab a(int i) {
        h4c h4cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = lm5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            h4cVar.getClass();
            i3 += i6;
            h4cVar = new xva(h4cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        eab eabVar = new eab(h4cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? eabVar.b(i + 1) : eabVar;
    }

    public final eab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        h4c h4cVar = this.b;
        h4cVar.getClass();
        return new eab(new zj0(h4cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(eab eabVar) {
        int i = this.d + (lm5.b[this.a][eabVar.a] >> 16);
        int i2 = eabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += eabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= eabVar.d;
    }

    public final eab d(int i, int i2) {
        int i3 = this.d;
        h4c h4cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = lm5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            h4cVar.getClass();
            i3 += i7;
            h4cVar = new xva(h4cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        h4cVar.getClass();
        return new eab(new xva(h4cVar, i2, i8), i, 0, i3 + i8);
    }

    public final eab e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = lm5.d[i3][i];
        h4c h4cVar = this.b;
        h4cVar.getClass();
        return new eab(new xva(new xva(h4cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", lm5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
