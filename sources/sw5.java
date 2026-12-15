// default package

import android.graphics.Insets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sw5 {
    public static final sw5 e = new sw5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public sw5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static sw5 a(sw5 sw5Var, sw5 sw5Var2) {
        return b(Math.max(sw5Var.a, sw5Var2.a), Math.max(sw5Var.b, sw5Var2.b), Math.max(sw5Var.c, sw5Var2.c), Math.max(sw5Var.d, sw5Var2.d));
    }

    public static sw5 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new sw5(i, i2, i3, i4);
    }

    public static sw5 c(Insets insets) {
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
        return td.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sw5.class != obj.getClass()) {
            return false;
        }
        sw5 sw5Var = (sw5) obj;
        return this.d == sw5Var.d && this.a == sw5Var.a && this.c == sw5Var.c && this.b == sw5Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
