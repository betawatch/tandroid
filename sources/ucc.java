// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ucc {
    public static final ucc f = new ucc(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public ucc(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public final void a(int i) {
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

    public final int b() {
        int g;
        int i;
        int g2;
        int i2 = this.d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            int i5 = this.b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.c[i4]).getClass();
                    g2 = em2.g(i6) + 8;
                } else if (i7 == 2) {
                    n61 n61Var = (n61) this.c[i4];
                    int g3 = em2.g(i6);
                    int size = n61Var.size();
                    i3 = ow6.f(size, size, g3, i3);
                } else if (i7 == 3) {
                    g = em2.g(i6) << 1;
                    i = ((ucc) this.c[i4]).b();
                } else {
                    if (i7 != 5) {
                        ou9.i(wt5.b());
                        return 0;
                    }
                    ((Integer) this.c[i4]).getClass();
                    g2 = em2.g(i6) + 4;
                }
                i3 = g2 + i3;
            } else {
                long longValue = ((Long) this.c[i4]).longValue();
                g = em2.g(i6);
                i = em2.i(longValue);
            }
            i3 = i + g + i3;
        }
        this.d = i3;
        return i3;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            w3d.b();
            return;
        }
        a(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(jcd jcdVar) {
        if (this.a != 0) {
            jcdVar.getClass();
            em2 em2Var = (em2) jcdVar.b;
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    em2Var.D(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    em2Var.s(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    em2Var.o(i3, (n61) obj);
                } else if (i4 == 3) {
                    em2Var.A(i3, 3);
                    ((ucc) obj).d(jcdVar);
                    em2Var.A(i3, 4);
                } else {
                    if (i4 != 5) {
                        okb.i(wt5.b());
                        return;
                    }
                    em2Var.q(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ucc)) {
            return false;
        }
        ucc uccVar = (ucc) obj;
        int i = this.a;
        if (i == uccVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = uccVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = uccVar.c;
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
        int i2 = (527 + i) * 31;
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
