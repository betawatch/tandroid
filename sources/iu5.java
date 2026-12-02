// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class iu5 implements Iterable {
    public static final iu5 d = new iu5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public iu5(int i, int i2, int i3) {
        if (i3 == 0) {
            te6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            te6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = e2f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iu5)) {
            return false;
        }
        if (isEmpty() && ((iu5) obj).isEmpty()) {
            return true;
        }
        iu5 iu5Var = (iu5) obj;
        return this.a == iu5Var.a && this.b == iu5Var.b;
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
        return new hu5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
