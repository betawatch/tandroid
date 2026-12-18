// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mi9 implements dz8, Serializable {
    public static final /* synthetic */ int c = 0;
    public final r93 a;
    public final r93 b;

    static {
        new mi9(p93.d, p93.c);
    }

    public mi9(r93 r93Var, r93 r93Var2) {
        this.a = r93Var;
        this.b = r93Var2;
        if (r93Var.compareTo(r93Var2) > 0 || r93Var == p93.c || r93Var2 == p93.d) {
            StringBuilder sb = new StringBuilder(16);
            r93Var.b(sb);
            sb.append("..");
            r93Var2.c(sb);
            nn6.k("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static mi9 a(Long l, Long l2) {
        return new mi9(new p93(l, (byte) 2), new q93(l2));
    }

    @Override // dz8
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mi9)) {
            return false;
        }
        mi9 mi9Var = (mi9) obj;
        return this.a.equals(mi9Var.a) && this.b.equals(mi9Var.b);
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
