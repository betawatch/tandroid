// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class at5 implements Iterable {
    public static final at5 d = new at5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public at5(int i, int i2, int i3) {
        if (i3 == 0) {
            ld6.l("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ld6.l("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = k7i.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof at5)) {
            return false;
        }
        if (isEmpty() && ((at5) obj).isEmpty()) {
            return true;
        }
        at5 at5Var = (at5) obj;
        return this.a == at5Var.a && this.b == at5Var.b;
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
        return new zs5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
