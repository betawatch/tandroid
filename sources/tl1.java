// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tl1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new tl1((char) 1, (char) 0);
    }

    public tl1(char c, char c2) {
        this.a = c;
        this.b = (char) c8f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tl1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (ey5.b(c, c2) > 0) {
            tl1 tl1Var = (tl1) obj;
            if (ey5.b(tl1Var.a, tl1Var.b) > 0) {
                return true;
            }
        }
        tl1 tl1Var2 = (tl1) obj;
        return c == tl1Var2.a && c2 == tl1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (ey5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new sl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
