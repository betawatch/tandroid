// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iya {
    public static final iya f = new iya(c1f.b, 0, 0, 0);
    public final int a;
    public final c1f b;
    public final int c;
    public final int d;
    public final byte e;

    public iya(c1f c1fVar, int i, int i2, int i3) {
        this.b = c1fVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final iya a(int i) {
        c1f c1fVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = qh5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            c1fVar.getClass();
            i3 += i6;
            c1fVar = new oka(c1fVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        iya iyaVar = new iya(c1fVar, i2, i9, i3 + i8);
        return i9 == 2078 ? iyaVar.b(i + 1) : iyaVar;
    }

    public final iya b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        c1f c1fVar = this.b;
        c1fVar.getClass();
        return new iya(new gk0(c1fVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(iya iyaVar) {
        int i = this.d + (qh5.b[this.a][iyaVar.a] >> 16);
        int i2 = iyaVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += iyaVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= iyaVar.d;
    }

    public final iya d(int i, int i2) {
        int i3 = this.d;
        c1f c1fVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = qh5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            c1fVar.getClass();
            i3 += i7;
            c1fVar = new oka(c1fVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        c1fVar.getClass();
        return new iya(new oka(c1fVar, i2, i8), i, 0, i3 + i8);
    }

    public final iya e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = qh5.d[i3][i];
        c1f c1fVar = this.b;
        c1fVar.getClass();
        return new iya(new oka(new oka(c1fVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", qh5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
