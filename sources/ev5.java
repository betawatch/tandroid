// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ev5 implements Iterable {
    public static final ev5 d = new ev5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public ev5(int i, int i2, int i3) {
        if (i3 == 0) {
            pf6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            pf6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = b3f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ev5)) {
            return false;
        }
        if (isEmpty() && ((ev5) obj).isEmpty()) {
            return true;
        }
        ev5 ev5Var = (ev5) obj;
        return this.a == ev5Var.a && this.b == ev5Var.b;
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
        return new dv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
