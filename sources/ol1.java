// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ol1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new ol1((char) 1, (char) 0);
    }

    public ol1(char c, char c2) {
        this.a = c;
        this.b = (char) j5f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ol1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (dw5.b(c, c2) > 0) {
            ol1 ol1Var = (ol1) obj;
            if (dw5.b(ol1Var.a, ol1Var.b) > 0) {
                return true;
            }
        }
        ol1 ol1Var2 = (ol1) obj;
        return c == ol1Var2.a && c2 == ol1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (dw5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new nl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
