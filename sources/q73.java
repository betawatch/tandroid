// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class q73 implements Comparable, Serializable {
    public final Comparable a;

    public q73(Comparable comparable) {
        this.a = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(q73 q73Var) {
        if (q73Var == o73.d) {
            return 1;
        }
        if (q73Var == o73.c) {
            return -1;
        }
        Comparable comparable = q73Var.a;
        int i = ab9.c;
        int compareTo = this.a.compareTo(comparable);
        return compareTo != 0 ? compareTo : Boolean.compare(this instanceof p73, q73Var instanceof p73);
    }

    public void b(StringBuilder sb) {
        sb.append('(');
        sb.append(this.a);
    }

    public void c(StringBuilder sb) {
        sb.append(this.a);
        sb.append(']');
    }

    public Comparable d() {
        return this.a;
    }

    public boolean e(Comparable comparable) {
        int i = ab9.c;
        return this.a.compareTo(comparable) < 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q73) {
            try {
                if (compareTo((q73) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public int hashCode() {
        return ~this.a.hashCode();
    }
}
