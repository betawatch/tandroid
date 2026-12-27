// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qb0 extends c43 {
    public final String a;
    public final String b;
    public final List c;
    public final c43 d;
    public final int e;

    public qb0(String str, String str2, List list, c43 c43Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = c43Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c43) {
            qb0 qb0Var = (qb0) ((c43) obj);
            if (this.a.equals(qb0Var.a)) {
                String str = qb0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(qb0Var.c)) {
                        c43 c43Var = qb0Var.d;
                        c43 c43Var2 = this.d;
                        if (c43Var2 != null ? c43Var2.equals(c43Var) : c43Var == null) {
                            if (this.e == qb0Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        c43 c43Var = this.d;
        return ((hashCode2 ^ (c43Var != null ? c43Var.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return ayb.j(sb, this.e, "}");
    }
}
