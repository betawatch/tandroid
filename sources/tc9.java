// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tc9 implements ut8, Serializable {
    public static final /* synthetic */ int c = 0;
    public final r73 a;
    public final r73 b;

    static {
        new tc9(p73.d, p73.c);
    }

    public tc9(r73 r73Var, r73 r73Var2) {
        this.a = r73Var;
        this.b = r73Var2;
        if (r73Var.compareTo(r73Var2) > 0 || r73Var == p73.c || r73Var2 == p73.d) {
            StringBuilder sb = new StringBuilder(16);
            r73Var.b(sb);
            sb.append("..");
            r73Var2.c(sb);
            ej6.j("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static tc9 a(Long l, Long l2) {
        return new tc9(new p73(l, (byte) 2), new q73(l2));
    }

    @Override // ut8
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tc9)) {
            return false;
        }
        tc9 tc9Var = (tc9) obj;
        return this.a.equals(tc9Var.a) && this.b.equals(tc9Var.b);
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
