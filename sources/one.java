// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class one {
    public static final one f = new one(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public one(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static one b() {
        return new one(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int b;
        int c;
        int b2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    b2 = i5e.b(i5 << 3) + 8;
                } else if (i6 == 2) {
                    f4e f4eVar = (f4e) this.c[i3];
                    int b3 = i5e.b(i5 << 3);
                    int j = f4eVar.j();
                    i2 = irb.h(j, j, b3, i2);
                } else if (i6 == 3) {
                    b = i5e.b(i5 << 3) << 1;
                    c = ((one) this.c[i3]).a();
                } else {
                    if (i6 != 5) {
                        qja.k(new uce());
                        return 0;
                    }
                    ((Integer) this.c[i3]).getClass();
                    b2 = i5e.b(i5 << 3) + 4;
                }
                i2 = b2 + i2;
            } else {
                long longValue = ((Long) this.c[i3]).longValue();
                b = i5e.b(i5 << 3);
                c = i5e.c(longValue);
            }
            i2 = c + b + i2;
        }
        this.d = i2;
        return i2;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            p4d.b();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(eb9 eb9Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((i5e) eb9Var.b).p(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((i5e) eb9Var.b).h(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ((i5e) eb9Var.b).e(i4, (f4e) obj);
                } else if (i3 == 3) {
                    ((i5e) eb9Var.b).m(i4, 3);
                    ((one) obj).d(eb9Var);
                    ((i5e) eb9Var.b).m(i4, 4);
                } else {
                    if (i3 != 5) {
                        llb.h(new uce());
                        return;
                    }
                    ((i5e) eb9Var.b).f(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof one)) {
            one oneVar = (one) obj;
            int i = this.a;
            if (i == oneVar.a) {
                int[] iArr = this.b;
                int[] iArr2 = oneVar.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.c;
                        Object[] objArr2 = oneVar.c;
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
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
