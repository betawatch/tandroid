// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ql1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new ql1((char) 1, (char) 0);
    }

    public ql1(char c, char c2) {
        this.a = c;
        this.b = (char) v5f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ql1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (fx5.b(c, c2) > 0) {
            ql1 ql1Var = (ql1) obj;
            if (fx5.b(ql1Var.a, ql1Var.b) > 0) {
                return true;
            }
        }
        ql1 ql1Var2 = (ql1) obj;
        return c == ql1Var2.a && c2 == ql1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (fx5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new pl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
