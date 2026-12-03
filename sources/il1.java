// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class il1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new il1((char) 1, (char) 0);
    }

    public il1(char c, char c2) {
        this.a = c;
        this.b = (char) c3f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof il1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (pv5.b(c, c2) > 0) {
            il1 il1Var = (il1) obj;
            if (pv5.b(il1Var.a, il1Var.b) > 0) {
                return true;
            }
        }
        il1 il1Var2 = (il1) obj;
        return c == il1Var2.a && c2 == il1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (pv5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new hl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
