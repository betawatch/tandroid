// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iy5 implements Iterable {
    public static final iy5 d = new iy5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public iy5(int i, int i2, int i3) {
        if (i3 == 0) {
            ji6.l("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ji6.l("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = nvh.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iy5)) {
            return false;
        }
        if (isEmpty() && ((iy5) obj).isEmpty()) {
            return true;
        }
        iy5 iy5Var = (iy5) obj;
        return this.a == iy5Var.a && this.b == iy5Var.b;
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
        return new hy5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
