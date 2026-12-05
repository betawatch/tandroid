// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mv5 implements Iterable {
    public static final mv5 d = new mv5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public mv5(int i, int i2, int i3) {
        if (i3 == 0) {
            zf6.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            zf6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = f5f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mv5)) {
            return false;
        }
        if (isEmpty() && ((mv5) obj).isEmpty()) {
            return true;
        }
        mv5 mv5Var = (mv5) obj;
        return this.a == mv5Var.a && this.b == mv5Var.b;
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
        return new lv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
