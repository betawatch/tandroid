// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class la3 implements Comparable, Serializable {
    public final Comparable a;

    public la3(Comparable comparable) {
        this.a = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(la3 la3Var) {
        if (la3Var == ja3.d) {
            return 1;
        }
        if (la3Var == ja3.c) {
            return -1;
        }
        Comparable comparable = la3Var.a;
        int i = bj9.c;
        int compareTo = this.a.compareTo(comparable);
        return compareTo != 0 ? compareTo : Boolean.compare(this instanceof ka3, la3Var instanceof ka3);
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
        int i = bj9.c;
        return this.a.compareTo(comparable) < 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof la3) {
            try {
                if (compareTo((la3) obj) == 0) {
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
