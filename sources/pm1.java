// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pm1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new pm1((char) 1, (char) 0);
    }

    public pm1(char c, char c2) {
        this.a = c;
        this.b = (char) xif.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pm1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (j36.b(c, c2) > 0) {
            pm1 pm1Var = (pm1) obj;
            if (j36.b(pm1Var.a, pm1Var.b) > 0) {
                return true;
            }
        }
        pm1 pm1Var2 = (pm1) obj;
        return c == pm1Var2.a && c2 == pm1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (j36.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new om1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
