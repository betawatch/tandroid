// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class n8b {
    public static final n8b f = new n8b(g2c.b, 0, 0, 0);
    public final int a;
    public final g2c b;
    public final int c;
    public final int d;
    public final byte e;

    public n8b(g2c g2cVar, int i, int i2, int i3) {
        this.b = g2cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final n8b a(int i) {
        g2c g2cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = nl5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            g2cVar.getClass();
            i3 += i6;
            g2cVar = new lua(g2cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        n8b n8bVar = new n8b(g2cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? n8bVar.b(i + 1) : n8bVar;
    }

    public final n8b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        g2c g2cVar = this.b;
        g2cVar.getClass();
        return new n8b(new zj0(g2cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(n8b n8bVar) {
        int i = this.d + (nl5.b[this.a][n8bVar.a] >> 16);
        int i2 = n8bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += n8bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= n8bVar.d;
    }

    public final n8b d(int i, int i2) {
        int i3 = this.d;
        g2c g2cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = nl5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            g2cVar.getClass();
            i3 += i7;
            g2cVar = new lua(g2cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        g2cVar.getClass();
        return new n8b(new lua(g2cVar, i2, i8), i, 0, i3 + i8);
    }

    public final n8b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = nl5.d[i3][i];
        g2c g2cVar = this.b;
        g2cVar.getClass();
        return new n8b(new lua(new lua(g2cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", nl5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
