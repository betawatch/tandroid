// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ab9 implements cs8, Serializable {
    public static final /* synthetic */ int c = 0;
    public final q73 a;
    public final q73 b;

    static {
        new ab9(o73.d, o73.c);
    }

    public ab9(q73 q73Var, q73 q73Var2) {
        this.a = q73Var;
        this.b = q73Var2;
        if (q73Var.compareTo(q73Var2) > 0 || q73Var == o73.c || q73Var2 == o73.d) {
            StringBuilder sb = new StringBuilder(16);
            q73Var.b(sb);
            sb.append("..");
            q73Var2.c(sb);
            ji6.l("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static ab9 a(Long l, Long l2) {
        return new ab9(new o73(l, (byte) 2), new p73(l2));
    }

    @Override // cs8
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ab9)) {
            return false;
        }
        ab9 ab9Var = (ab9) obj;
        return this.a.equals(ab9Var.a) && this.b.equals(ab9Var.b);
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
