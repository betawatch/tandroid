// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u36 implements Iterable {
    public static final u36 d = new u36(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public u36(int i, int i2, int i3) {
        if (i3 == 0) {
            no6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            no6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = h3h.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u36)) {
            return false;
        }
        if (isEmpty() && ((u36) obj).isEmpty()) {
            return true;
        }
        u36 u36Var = (u36) obj;
        return this.a == u36Var.a && this.b == u36Var.b;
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
        return new t36(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
