// default package

import android.graphics.Insets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u16 {
    public static final u16 e = new u16(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public u16(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static u16 a(u16 u16Var, u16 u16Var2) {
        return b(Math.max(u16Var.a, u16Var2.a), Math.max(u16Var.b, u16Var2.b), Math.max(u16Var.c, u16Var2.c), Math.max(u16Var.d, u16Var2.d));
    }

    public static u16 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new u16(i, i2, i3, i4);
    }

    public static u16 c(Insets insets) {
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
        return ud.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u16.class != obj.getClass()) {
            return false;
        }
        u16 u16Var = (u16) obj;
        return this.d == u16Var.d && this.a == u16Var.a && this.c == u16Var.c && this.b == u16Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
