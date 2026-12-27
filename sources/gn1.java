// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gn1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new gn1((char) 1, (char) 0);
    }

    public gn1(char c, char c2) {
        this.a = c;
        this.b = (char) h3h.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gn1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (g46.d(c, c2) > 0) {
            gn1 gn1Var = (gn1) obj;
            if (g46.d(gn1Var.a, gn1Var.b) > 0) {
                return true;
            }
        }
        gn1 gn1Var2 = (gn1) obj;
        return c == gn1Var2.a && c2 == gn1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (g46.d(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fn1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
