// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bk9 implements n09, Serializable {
    public static final /* synthetic */ int c = 0;
    public final ma3 a;
    public final ma3 b;

    static {
        new bk9(ka3.d, ka3.c);
    }

    public bk9(ma3 ma3Var, ma3 ma3Var2) {
        this.a = ma3Var;
        this.b = ma3Var2;
        if (ma3Var.compareTo(ma3Var2) > 0 || ma3Var == ka3.c || ma3Var2 == ka3.d) {
            StringBuilder sb = new StringBuilder(16);
            ma3Var.b(sb);
            sb.append("..");
            ma3Var2.c(sb);
            po6.j("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static bk9 a(Long l, Long l2) {
        return new bk9(new ka3(l, (byte) 2), new la3(l2));
    }

    @Override // n09
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bk9)) {
            return false;
        }
        bk9 bk9Var = (bk9) obj;
        return this.a.equals(bk9Var.a) && this.b.equals(bk9Var.b);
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
