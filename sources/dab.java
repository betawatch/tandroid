// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dab {
    public static final dab f = new dab(f4c.b, 0, 0, 0);
    public final int a;
    public final f4c b;
    public final int c;
    public final int d;
    public final byte e;

    public dab(f4c f4cVar, int i, int i2, int i3) {
        this.b = f4cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final dab a(int i) {
        f4c f4cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = km5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            f4cVar.getClass();
            i3 += i6;
            f4cVar = new wva(f4cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        dab dabVar = new dab(f4cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? dabVar.b(i + 1) : dabVar;
    }

    public final dab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        f4c f4cVar = this.b;
        f4cVar.getClass();
        return new dab(new zj0(f4cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(dab dabVar) {
        int i = this.d + (km5.b[this.a][dabVar.a] >> 16);
        int i2 = dabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += dabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= dabVar.d;
    }

    public final dab d(int i, int i2) {
        int i3 = this.d;
        f4c f4cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = km5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            f4cVar.getClass();
            i3 += i7;
            f4cVar = new wva(f4cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        f4cVar.getClass();
        return new dab(new wva(f4cVar, i2, i8), i, 0, i3 + i8);
    }

    public final dab e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = km5.d[i3][i];
        f4c f4cVar = this.b;
        f4cVar.getClass();
        return new dab(new wva(new wva(f4cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", km5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
