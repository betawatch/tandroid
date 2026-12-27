// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rib {
    public static final rib f = new rib(owd.b, 0, 0, 0);
    public final int a;
    public final owd b;
    public final int c;
    public final int d;
    public final byte e;

    public rib(owd owdVar, int i, int i2, int i3) {
        this.b = owdVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final rib a(int i) {
        owd owdVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = bs5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            owdVar.getClass();
            i3 += i6;
            owdVar = new k4b(owdVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        rib ribVar = new rib(owdVar, i2, i9, i3 + i8);
        return i9 == 2078 ? ribVar.b(i + 1) : ribVar;
    }

    public final rib b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        owd owdVar = this.b;
        owdVar.getClass();
        return new rib(new hl0(owdVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(rib ribVar) {
        int i = this.d + (bs5.b[this.a][ribVar.a] >> 16);
        int i2 = ribVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += ribVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= ribVar.d;
    }

    public final rib d(int i, int i2) {
        int i3 = this.d;
        owd owdVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = bs5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            owdVar.getClass();
            i3 += i7;
            owdVar = new k4b(owdVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        owdVar.getClass();
        return new rib(new k4b(owdVar, i2, i8), i, 0, i3 + i8);
    }

    public final rib e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = bs5.d[i3][i];
        owd owdVar = this.b;
        owdVar.getClass();
        return new rib(new k4b(new k4b(owdVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", bs5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
