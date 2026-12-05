// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n7b {
    public static final n7b f = new n7b(l1c.b, 0, 0, 0);
    public final int a;
    public final l1c b;
    public final int c;
    public final int d;
    public final byte e;

    public n7b(l1c l1cVar, int i, int i2, int i3) {
        this.b = l1cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final n7b a(int i) {
        l1c l1cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = ek5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            l1cVar.getClass();
            i3 += i6;
            l1cVar = new hta(l1cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        n7b n7bVar = new n7b(l1cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? n7bVar.b(i + 1) : n7bVar;
    }

    public final n7b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        l1c l1cVar = this.b;
        l1cVar.getClass();
        return new n7b(new oj0(l1cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(n7b n7bVar) {
        int i = this.d + (ek5.b[this.a][n7bVar.a] >> 16);
        int i2 = n7bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += n7bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= n7bVar.d;
    }

    public final n7b d(int i, int i2) {
        int i3 = this.d;
        l1c l1cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = ek5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            l1cVar.getClass();
            i3 += i7;
            l1cVar = new hta(l1cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        l1cVar.getClass();
        return new n7b(new hta(l1cVar, i2, i8), i, 0, i3 + i8);
    }

    public final n7b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = ek5.d[i3][i];
        l1c l1cVar = this.b;
        l1cVar.getClass();
        return new n7b(new hta(new hta(l1cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ek5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
