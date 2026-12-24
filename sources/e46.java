// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e46 implements Iterable {
    public static final e46 d = new e46(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public e46(int i, int i2, int i3) {
        if (i3 == 0) {
            wo6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            wo6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = klf.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e46)) {
            return false;
        }
        if (isEmpty() && ((e46) obj).isEmpty()) {
            return true;
        }
        e46 e46Var = (e46) obj;
        return this.a == e46Var.a && this.b == e46Var.b;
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
        return new d46(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
