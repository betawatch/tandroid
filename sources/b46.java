// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b46 implements Iterable {
    public static final b46 d = new b46(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public b46(int i, int i2, int i3) {
        if (i3 == 0) {
            to6.k("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            to6.k("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = ckf.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b46)) {
            return false;
        }
        if (isEmpty() && ((b46) obj).isEmpty()) {
            return true;
        }
        b46 b46Var = (b46) obj;
        return this.a == b46Var.a && this.b == b46Var.b;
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
        return new a46(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
