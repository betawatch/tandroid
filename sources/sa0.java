// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sa0 extends h33 {
    public final String a;
    public final String b;
    public final List c;
    public final h33 d;
    public final int e;

    public sa0(String str, String str2, List list, h33 h33Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = h33Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h33) {
            sa0 sa0Var = (sa0) ((h33) obj);
            if (this.a.equals(sa0Var.a)) {
                String str = sa0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(sa0Var.c)) {
                        h33 h33Var = sa0Var.d;
                        h33 h33Var2 = this.d;
                        if (h33Var2 != null ? h33Var2.equals(h33Var) : h33Var == null) {
                            if (this.e == sa0Var.e) {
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
        h33 h33Var = this.d;
        return ((hashCode2 ^ (h33Var != null ? h33Var.hashCode() : 0)) * 1000003) ^ this.e;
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
        return cyb.h(sb, this.e, "}");
    }
}
