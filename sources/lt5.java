// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lt5 implements Iterable {
    public static final lt5 d = new lt5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public lt5(int i, int i2, int i3) {
        if (i3 == 0) {
            wd6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            wd6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = a1f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lt5)) {
            return false;
        }
        if (isEmpty() && ((lt5) obj).isEmpty()) {
            return true;
        }
        lt5 lt5Var = (lt5) obj;
        return this.a == lt5Var.a && this.b == lt5Var.b;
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
        return new kt5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
