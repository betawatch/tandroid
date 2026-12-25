// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ta3 implements Comparable, Serializable {
    public final Comparable a;

    public ta3(Comparable comparable) {
        this.a = comparable;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ta3 ta3Var) {
        if (ta3Var == ra3.d) {
            return 1;
        }
        if (ta3Var == ra3.c) {
            return -1;
        }
        Comparable comparable = ta3Var.a;
        int i = gj9.c;
        int compareTo = this.a.compareTo(comparable);
        return compareTo != 0 ? compareTo : Boolean.compare(this instanceof sa3, ta3Var instanceof sa3);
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
        int i = gj9.c;
        return this.a.compareTo(comparable) < 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ta3) {
            try {
                if (compareTo((ta3) obj) == 0) {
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
