// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s8b {
    public static final s8b f = new s8b(m2c.b, 0, 0, 0);
    public final int a;
    public final m2c b;
    public final int c;
    public final int d;
    public final byte e;

    public s8b(m2c m2cVar, int i, int i2, int i3) {
        this.b = m2cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final s8b a(int i) {
        m2c m2cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = ol5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            m2cVar.getClass();
            i3 += i6;
            m2cVar = new rua(m2cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        s8b s8bVar = new s8b(m2cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? s8bVar.b(i + 1) : s8bVar;
    }

    public final s8b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        m2c m2cVar = this.b;
        m2cVar.getClass();
        return new s8b(new yj0(m2cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(s8b s8bVar) {
        int i = this.d + (ol5.b[this.a][s8bVar.a] >> 16);
        int i2 = s8bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += s8bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= s8bVar.d;
    }

    public final s8b d(int i, int i2) {
        int i3 = this.d;
        m2c m2cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = ol5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            m2cVar.getClass();
            i3 += i7;
            m2cVar = new rua(m2cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        m2cVar.getClass();
        return new s8b(new rua(m2cVar, i2, i8), i, 0, i3 + i8);
    }

    public final s8b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = ol5.d[i3][i];
        m2c m2cVar = this.b;
        m2cVar.getClass();
        return new s8b(new rua(new rua(m2cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ol5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
