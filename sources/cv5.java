// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cv5 implements Iterable {
    public static final cv5 d = new cv5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public cv5(int i, int i2, int i3) {
        if (i3 == 0) {
            nf6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            nf6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = b3f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cv5)) {
            return false;
        }
        if (isEmpty() && ((cv5) obj).isEmpty()) {
            return true;
        }
        cv5 cv5Var = (cv5) obj;
        return this.a == cv5Var.a && this.b == cv5Var.b;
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
        return new bv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
