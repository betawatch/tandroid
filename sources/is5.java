// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class is5 implements Iterable {
    public static final is5 d = new is5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public is5(int i, int i2, int i3) {
        if (i3 == 0) {
            kr5.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            kr5.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = gze.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof is5)) {
            return false;
        }
        if (isEmpty() && ((is5) obj).isEmpty()) {
            return true;
        }
        is5 is5Var = (is5) obj;
        return this.a == is5Var.a && this.b == is5Var.b;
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
        return new hs5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
