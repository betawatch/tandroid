// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fab {
    public static final fab f = new fab(cse.b, 0, 0, 0);
    public final int a;
    public final cse b;
    public final int c;
    public final int d;
    public final byte e;

    public fab(cse cseVar, int i, int i2, int i3) {
        this.b = cseVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final fab a(int i) {
        cse cseVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = qm5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            cseVar.getClass();
            i3 += i6;
            cseVar = new cwa(cseVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        fab fabVar = new fab(cseVar, i2, i9, i3 + i8);
        return i9 == 2078 ? fabVar.b(i + 1) : fabVar;
    }

    public final fab b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        cse cseVar = this.b;
        cseVar.getClass();
        return new fab(new nk0(cseVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(fab fabVar) {
        int i = this.d + (qm5.b[this.a][fabVar.a] >> 16);
        int i2 = fabVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += fabVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= fabVar.d;
    }

    public final fab d(int i, int i2) {
        int i3 = this.d;
        cse cseVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = qm5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            cseVar.getClass();
            i3 += i7;
            cseVar = new cwa(cseVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        cseVar.getClass();
        return new fab(new cwa(cseVar, i2, i8), i, 0, i3 + i8);
    }

    public final fab e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = qm5.d[i3][i];
        cse cseVar = this.b;
        cseVar.getClass();
        return new fab(new cwa(new cwa(cseVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", qm5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
