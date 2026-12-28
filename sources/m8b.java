// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m8b {
    public static final m8b f = new m8b(bpe.b, 0, 0, 0);
    public final int a;
    public final bpe b;
    public final int c;
    public final int d;
    public final byte e;

    public m8b(bpe bpeVar, int i, int i2, int i3) {
        this.b = bpeVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final m8b a(int i) {
        bpe bpeVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = om5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            bpeVar.getClass();
            i3 += i6;
            bpeVar = new iua(bpeVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        m8b m8bVar = new m8b(bpeVar, i2, i9, i3 + i8);
        return i9 == 2078 ? m8bVar.b(i + 1) : m8bVar;
    }

    public final m8b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        bpe bpeVar = this.b;
        bpeVar.getClass();
        return new m8b(new nk0(bpeVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(m8b m8bVar) {
        int i = this.d + (om5.b[this.a][m8bVar.a] >> 16);
        int i2 = m8bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += m8bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= m8bVar.d;
    }

    public final m8b d(int i, int i2) {
        int i3 = this.d;
        bpe bpeVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = om5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            bpeVar.getClass();
            i3 += i7;
            bpeVar = new iua(bpeVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        bpeVar.getClass();
        return new m8b(new iua(bpeVar, i2, i8), i, 0, i3 + i8);
    }

    public final m8b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = om5.d[i3][i];
        bpe bpeVar = this.b;
        bpeVar.getClass();
        return new m8b(new iua(new iua(bpeVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", om5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
