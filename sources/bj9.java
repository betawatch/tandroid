// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bj9 implements nz8, Serializable {
    public static final /* synthetic */ int c = 0;
    public final la3 a;
    public final la3 b;

    static {
        new bj9(ja3.d, ja3.c);
    }

    public bj9(la3 la3Var, la3 la3Var2) {
        this.a = la3Var;
        this.b = la3Var2;
        if (la3Var.compareTo(la3Var2) > 0 || la3Var == ja3.c || la3Var2 == ja3.d) {
            StringBuilder sb = new StringBuilder(16);
            la3Var.b(sb);
            sb.append("..");
            la3Var2.c(sb);
            no6.j("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static bj9 a(Long l, Long l2) {
        return new bj9(new ja3(l, (byte) 2), new ka3(l2));
    }

    @Override // nz8
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bj9)) {
            return false;
        }
        bj9 bj9Var = (bj9) obj;
        return this.a.equals(bj9Var.a) && this.b.equals(bj9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.a.b(sb);
        sb.append("..");
        this.b.c(sb);
        return sb.toString();
    }
}
