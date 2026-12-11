// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tw5 implements Iterable {
    public static final tw5 d = new tw5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public tw5(int i, int i2, int i3) {
        if (i3 == 0) {
            ih6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ih6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = v5f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tw5)) {
            return false;
        }
        if (isEmpty() && ((tw5) obj).isEmpty()) {
            return true;
        }
        tw5 tw5Var = (tw5) obj;
        return this.a == tw5Var.a && this.b == tw5Var.b;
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
        return new sw5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
