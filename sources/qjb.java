// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qjb {
    public static final qjb f = new qjb(ayd.b, 0, 0, 0);
    public final int a;
    public final ayd b;
    public final int c;
    public final int d;
    public final byte e;

    public qjb(ayd aydVar, int i, int i2, int i3) {
        this.b = aydVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final qjb a(int i) {
        ayd aydVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = ds5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            aydVar.getClass();
            i3 += i6;
            aydVar = new j5b(aydVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        qjb qjbVar = new qjb(aydVar, i2, i9, i3 + i8);
        return i9 == 2078 ? qjbVar.b(i + 1) : qjbVar;
    }

    public final qjb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        ayd aydVar = this.b;
        aydVar.getClass();
        return new qjb(new hl0(aydVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(qjb qjbVar) {
        int i = this.d + (ds5.b[this.a][qjbVar.a] >> 16);
        int i2 = qjbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += qjbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= qjbVar.d;
    }

    public final qjb d(int i, int i2) {
        int i3 = this.d;
        ayd aydVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = ds5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            aydVar.getClass();
            i3 += i7;
            aydVar = new j5b(aydVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        aydVar.getClass();
        return new qjb(new j5b(aydVar, i2, i8), i, 0, i3 + i8);
    }

    public final qjb e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = ds5.d[i3][i];
        ayd aydVar = this.b;
        aydVar.getClass();
        return new qjb(new j5b(new j5b(aydVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ds5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
