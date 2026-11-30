// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jk1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new jk1((char) 1, (char) 0);
    }

    public jk1(char c, char c2) {
        this.a = c;
        this.b = (char) gze.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jk1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (us5.b(c, c2) > 0) {
            jk1 jk1Var = (jk1) obj;
            if (us5.b(jk1Var.a, jk1Var.b) > 0) {
                return true;
            }
        }
        jk1 jk1Var2 = (jk1) obj;
        return c == jk1Var2.a && c2 == jk1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (us5.b(c, c2) > 0) {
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
