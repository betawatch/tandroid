// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hn1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new hn1((char) 1, (char) 0);
    }

    public hn1(char c, char c2) {
        this.a = c;
        this.b = (char) r4h.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hn1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (i46.d(c, c2) > 0) {
            hn1 hn1Var = (hn1) obj;
            if (i46.d(hn1Var.a, hn1Var.b) > 0) {
                return true;
            }
        }
        hn1 hn1Var2 = (hn1) obj;
        return c == hn1Var2.a && c2 == hn1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (i46.d(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gn1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
