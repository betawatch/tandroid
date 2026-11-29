// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dt5 implements Iterable {
    public static final dt5 d = new dt5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public dt5(int i, int i2, int i3) {
        if (i3 == 0) {
            no5.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            no5.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = sze.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dt5)) {
            return false;
        }
        if (isEmpty() && ((dt5) obj).isEmpty()) {
            return true;
        }
        dt5 dt5Var = (dt5) obj;
        return this.a == dt5Var.a && this.b == dt5Var.b;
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
        return new ct5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
