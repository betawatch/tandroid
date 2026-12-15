// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rx5 implements Iterable {
    public static final rx5 d = new rx5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public rx5(int i, int i2, int i3) {
        if (i3 == 0) {
            gi6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            gi6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = a8f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rx5)) {
            return false;
        }
        if (isEmpty() && ((rx5) obj).isEmpty()) {
            return true;
        }
        rx5 rx5Var = (rx5) obj;
        return this.a == rx5Var.a && this.b == rx5Var.b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new qx5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
