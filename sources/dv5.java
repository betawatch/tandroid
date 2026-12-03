// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dv5 implements Iterable {
    public static final dv5 d = new dv5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public dv5(int i, int i2, int i3) {
        if (i3 == 0) {
            of6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            of6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = c3f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dv5)) {
            return false;
        }
        if (isEmpty() && ((dv5) obj).isEmpty()) {
            return true;
        }
        dv5 dv5Var = (dv5) obj;
        return this.a == dv5Var.a && this.b == dv5Var.b;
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
        return new cv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
