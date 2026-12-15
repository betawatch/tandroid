// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sx5 implements Iterable {
    public static final sx5 d = new sx5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public sx5(int i, int i2, int i3) {
        if (i3 == 0) {
            hi6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            hi6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = c8f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sx5)) {
            return false;
        }
        if (isEmpty() && ((sx5) obj).isEmpty()) {
            return true;
        }
        sx5 sx5Var = (sx5) obj;
        return this.a == sx5Var.a && this.b == sx5Var.b;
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
        return new rx5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
