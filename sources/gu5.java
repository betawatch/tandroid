// default package

import android.graphics.Insets;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gu5 {
    public static final gu5 e = new gu5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public gu5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static gu5 a(gu5 gu5Var, gu5 gu5Var2) {
        return b(Math.max(gu5Var.a, gu5Var2.a), Math.max(gu5Var.b, gu5Var2.b), Math.max(gu5Var.c, gu5Var2.c), Math.max(gu5Var.d, gu5Var2.d));
    }

    public static gu5 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new gu5(i, i2, i3, i4);
    }

    public static gu5 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return es.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gu5.class != obj.getClass()) {
            return false;
        }
        gu5 gu5Var = (gu5) obj;
        return this.d == gu5Var.d && this.a == gu5Var.a && this.c == gu5Var.c && this.b == gu5Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
