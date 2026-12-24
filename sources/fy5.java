// default package

import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fy5 implements Iterable {
    public static final fy5 d = new fy5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public fy5(int i, int i2, int i3) {
        if (i3 == 0) {
            vi6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            vi6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = kbf.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fy5)) {
            return false;
        }
        if (isEmpty() && ((fy5) obj).isEmpty()) {
            return true;
        }
        fy5 fy5Var = (fy5) obj;
        return this.a == fy5Var.a && this.b == fy5Var.b;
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
        return new ey5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
