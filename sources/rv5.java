// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rv5 implements Iterable {
    public static final rv5 d = new rv5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public rv5(int i, int i2, int i3) {
        if (i3 == 0) {
            eg6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            eg6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = j5f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rv5)) {
            return false;
        }
        if (isEmpty() && ((rv5) obj).isEmpty()) {
            return true;
        }
        rv5 rv5Var = (rv5) obj;
        return this.a == rv5Var.a && this.b == rv5Var.b;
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
        return new qv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
