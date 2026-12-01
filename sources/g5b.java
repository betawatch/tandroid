// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class g5b {
    public static final g5b f = new g5b(dzb.b, 0, 0, 0);
    public final int a;
    public final dzb b;
    public final int c;
    public final int d;
    public final byte e;

    public g5b(dzb dzbVar, int i, int i2, int i3) {
        this.b = dzbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final g5b a(int i) {
        dzb dzbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = aj5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            dzbVar.getClass();
            i3 += i6;
            dzbVar = new fra(dzbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        g5b g5bVar = new g5b(dzbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? g5bVar.b(i + 1) : g5bVar;
    }

    public final g5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        dzb dzbVar = this.b;
        dzbVar.getClass();
        return new g5b(new aj0(dzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(g5b g5bVar) {
        int i = this.d + (aj5.b[this.a][g5bVar.a] >> 16);
        int i2 = g5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += g5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= g5bVar.d;
    }

    public final g5b d(int i, int i2) {
        int i3 = this.d;
        dzb dzbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = aj5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            dzbVar.getClass();
            i3 += i7;
            dzbVar = new fra(dzbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        dzbVar.getClass();
        return new g5b(new fra(dzbVar, i2, i8), i, 0, i3 + i8);
    }

    public final g5b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = aj5.d[i3][i];
        dzb dzbVar = this.b;
        dzbVar.getClass();
        return new g5b(new fra(new fra(dzbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", aj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
