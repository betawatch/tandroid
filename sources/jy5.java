// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jy5 implements Iterable {
    public static final jy5 d = new jy5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public jy5(int i, int i2, int i3) {
        if (i3 == 0) {
            ej6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ej6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = ezh.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jy5)) {
            return false;
        }
        if (isEmpty() && ((jy5) obj).isEmpty()) {
            return true;
        }
        jy5 jy5Var = (jy5) obj;
        return this.a == jy5Var.a && this.b == jy5Var.b;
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
        return new iy5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
