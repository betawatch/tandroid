// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class r73 implements Comparable, Serializable {
    public final Comparable a;

    public r73(Comparable comparable) {
        this.a = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(r73 r73Var) {
        if (r73Var == p73.d) {
            return 1;
        }
        if (r73Var == p73.c) {
            return -1;
        }
        Comparable comparable = r73Var.a;
        int i = tc9.c;
        int compareTo = this.a.compareTo(comparable);
        return compareTo != 0 ? compareTo : Boolean.compare(this instanceof q73, r73Var instanceof q73);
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
        int i = tc9.c;
        return this.a.compareTo(comparable) < 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r73) {
            try {
                if (compareTo((r73) obj) == 0) {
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
