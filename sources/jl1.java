// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jl1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new jl1((char) 1, (char) 0);
    }

    public jl1(char c, char c2) {
        this.a = c;
        this.b = (char) b3f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jl1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (qv5.b(c, c2) > 0) {
            jl1 jl1Var = (jl1) obj;
            if (qv5.b(jl1Var.a, jl1Var.b) > 0) {
                return true;
            }
        }
        jl1 jl1Var2 = (jl1) obj;
        return c == jl1Var2.a && c2 == jl1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (qv5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new il1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
