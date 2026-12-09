// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mdf {
    public static final mdf f = new mdf(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public mdf(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static mdf b() {
        return new mdf(0, new int[8], new Object[8], true);
    }

    public final void a(int i, Object obj) {
        if (!this.e) {
            c9d.b();
            return;
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final void c(zxe zxeVar) {
        if (this.a != 0) {
            zxeVar.getClass();
            gxe gxeVar = (gxe) zxeVar.a;
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    long longValue = ((Long) obj).longValue();
                    gxeVar.c(i3, 0);
                    gxeVar.d(longValue);
                } else if (i4 == 1) {
                    long longValue2 = ((Long) obj).longValue();
                    gxeVar.c(i3, 1);
                    gxeVar.j(longValue2);
                } else if (i4 == 2) {
                    zxeVar.b(i3, (nwe) obj);
                } else if (i4 == 3) {
                    gxeVar.c(i3, 3);
                    ((mdf) obj).c(zxeVar);
                    gxeVar.c(i3, 4);
                } else if (i4 != 5) {
                    bqb.f(new r3f("Protocol message tag had invalid wire type."));
                    return;
                } else {
                    int intValue = ((Integer) obj).intValue();
                    gxeVar.c(i3, 5);
                    gxeVar.l(intValue);
                }
            }
        }
    }

    public final int d() {
        int n;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                n = gxe.n(i5, ((Long) this.c[i3]).longValue());
            } else if (i6 == 1) {
                ((Long) this.c[i3]).getClass();
                n = gxe.r(i5);
            } else if (i6 == 2) {
                n = gxe.i(i5, (nwe) this.c[i3]);
            } else if (i6 == 3) {
                i2 = ((mdf) this.c[i3]).d() + (gxe.m(i5) << 1) + i2;
            } else {
                if (i6 != 5) {
                    zma.k(new r3f("Protocol message tag had invalid wire type."));
                    return 0;
                }
                ((Integer) this.c[i3]).getClass();
                n = gxe.v(i5);
            }
            i2 = n + i2;
        }
        this.d = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof mdf)) {
            return false;
        }
        mdf mdfVar = (mdf) obj;
        int i = this.a;
        if (i == mdfVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = mdfVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = mdfVar.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
