// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jk1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new jk1((char) 1, (char) 0);
    }

    public jk1(char c, char c2) {
        this.a = c;
        this.b = (char) a1f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jk1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (xt5.b(c, c2) > 0) {
            jk1 jk1Var = (jk1) obj;
            if (xt5.b(jk1Var.a, jk1Var.b) > 0) {
                return true;
            }
        }
        jk1 jk1Var2 = (jk1) obj;
        return c == jk1Var2.a && c2 == jk1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (xt5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ik1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
