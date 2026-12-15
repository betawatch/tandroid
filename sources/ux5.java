// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ux5 implements Iterable {
    public static final ux5 d = new ux5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public ux5(int i, int i2, int i3) {
        if (i3 == 0) {
            ji6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ji6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = e8f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ux5)) {
            return false;
        }
        if (isEmpty() && ((ux5) obj).isEmpty()) {
            return true;
        }
        ux5 ux5Var = (ux5) obj;
        return this.a == ux5Var.a && this.b == ux5Var.b;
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
        return new tx5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
