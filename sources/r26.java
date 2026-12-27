// default package

import android.graphics.Insets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r26 {
    public static final r26 e = new r26(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public r26(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static r26 a(r26 r26Var, r26 r26Var2) {
        return b(Math.max(r26Var.a, r26Var2.a), Math.max(r26Var.b, r26Var2.b), Math.max(r26Var.c, r26Var2.c), Math.max(r26Var.d, r26Var2.d));
    }

    public static r26 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new r26(i, i2, i3, i4);
    }

    public static r26 c(Insets insets) {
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
        return te.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r26.class != obj.getClass()) {
            return false;
        }
        r26 r26Var = (r26) obj;
        return this.d == r26Var.d && this.a == r26Var.a && this.c == r26Var.c && this.b == r26Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
