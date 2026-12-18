// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g35 {
    public final f35 a;
    public final int[] b;

    public g35(f35 f35Var, int[] iArr) {
        if (iArr.length == 0) {
            ce8.d();
            throw null;
        }
        this.a = f35Var;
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

    public final g35 a(g35 g35Var) {
        f35 f35Var = g35Var.a;
        f35 f35Var2 = this.a;
        if (!f35Var2.equals(f35Var)) {
            nn6.k("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (e()) {
            return g35Var;
        }
        if (g35Var.e()) {
            return this;
        }
        int[] iArr = g35Var.b;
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
        return new g35(f35Var2, iArr3);
    }

    public final int b(int i) {
        if (i == 0) {
            return c(0);
        }
        int[] iArr = this.b;
        if (i != 1) {
            int i2 = iArr[0];
            int length = iArr.length;
            for (int i3 = 1; i3 < length; i3++) {
                i2 = this.a.c(i, i2) ^ iArr[i3];
            }
            return i2;
        }
        int i4 = 0;
        for (int i5 : iArr) {
            f35 f35Var = f35.h;
            i4 ^= i5;
        }
        return i4;
    }

    public final int c(int i) {
        return this.b[(r1.length - 1) - i];
    }

    public final int d() {
        return this.b.length - 1;
    }

    public final boolean e() {
        return this.b[0] == 0;
    }

    public final g35 f(int i) {
        f35 f35Var = this.a;
        if (i == 0) {
            return f35Var.c;
        }
        if (i == 1) {
            return this;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = f35Var.c(iArr[i2], i);
        }
        return new g35(f35Var, iArr2);
    }

    public final g35 g(g35 g35Var) {
        f35 f35Var = g35Var.a;
        f35 f35Var2 = this.a;
        if (!f35Var2.equals(f35Var)) {
            nn6.k("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (e() || g35Var.e()) {
            return f35Var2.c;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = g35Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = iArr3[i4] ^ f35Var2.c(i2, iArr2[i3]);
            }
        }
        return new g35(f35Var2, iArr3);
    }

    public final g35 h(int i, int i2) {
        if (i < 0) {
            ce8.d();
            return null;
        }
        f35 f35Var = this.a;
        if (i2 == 0) {
            return f35Var.c;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = f35Var.c(iArr[i3], i2);
        }
        return new g35(f35Var, iArr2);
    }

    public final String toString() {
        if (e()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(d() << 3);
        for (int d = d(); d >= 0; d--) {
            int c = c(d);
            if (c != 0) {
                if (c < 0) {
                    if (d == d()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    c = -c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (d == 0 || c != 1) {
                    f35 f35Var = this.a;
                    if (c == 0) {
                        f35Var.getClass();
                        ce8.d();
                        return null;
                    }
                    int i = f35Var.b[c];
                    if (i == 0) {
                        sb.append('1');
                    } else if (i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i);
                    }
                }
                if (d != 0) {
                    if (d == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(d);
                    }
                }
            }
        }
        return sb.toString();
    }
}
