// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e45 {
    public final d45 a;
    public final int[] b;

    public e45(d45 d45Var, int[] iArr) {
        if (iArr.length == 0) {
            le8.d();
            throw null;
        }
        this.a = d45Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int i2 = length - i;
        int[] iArr2 = new int[i2];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, i2);
    }

    public final e45 a(e45 e45Var) {
        d45 d45Var = e45Var.a;
        d45 d45Var2 = this.a;
        if (!d45Var2.equals(d45Var)) {
            no6.j("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (d()) {
            return e45Var;
        }
        if (e45Var.d()) {
            return this;
        }
        int[] iArr = e45Var.b;
        int[] iArr2 = this.b;
        if (iArr2.length > iArr.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = iArr2[i - length] ^ iArr[i];
        }
        return new e45(d45Var2, iArr3);
    }

    public final int b(int i) {
        return this.b[(r1.length - 1) - i];
    }

    public final int c() {
        return this.b.length - 1;
    }

    public final boolean d() {
        return this.b[0] == 0;
    }

    public final e45 e(int i) {
        d45 d45Var = this.a;
        if (i == 0) {
            return d45Var.c;
        }
        if (i == 1) {
            return this;
        }
        int d = d45Var.d(i);
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = d45Var.f(iArr[i2], d);
        }
        return new e45(d45Var, iArr2);
    }

    public final e45 f(e45 e45Var) {
        d45 d45Var = e45Var.a;
        d45 d45Var2 = this.a;
        if (!d45Var2.equals(d45Var)) {
            no6.j("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (d() || e45Var.d()) {
            return d45Var2.c;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = e45Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                int d = d45Var2.d(i2);
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = iArr3[i4] ^ d45Var2.f(iArr2[i3], d);
                }
            }
        }
        return new e45(d45Var2, iArr3);
    }

    public final e45 g(int i, int i2) {
        if (i < 0) {
            le8.d();
            return null;
        }
        d45 d45Var = this.a;
        if (i2 == 0) {
            return d45Var.c;
        }
        int d = d45Var.d(i2);
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = d45Var.f(iArr[i3], d);
        }
        return new e45(d45Var, iArr2);
    }

    public final String toString() {
        if (d()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(c() << 3);
        for (int c = c(); c >= 0; c--) {
            int b = b(c);
            if (b != 0) {
                if (b < 0) {
                    if (c == c()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    b = -b;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (c == 0 || b != 1) {
                    int d = this.a.d(b);
                    if (d == 0) {
                        sb.append('1');
                    } else if (d == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(d);
                    }
                }
                if (c != 0) {
                    if (c == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}
