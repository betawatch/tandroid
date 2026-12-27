// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qb0 extends b43 {
    public final String a;
    public final String b;
    public final List c;
    public final b43 d;
    public final int e;

    public qb0(String str, String str2, List list, b43 b43Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = b43Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b43) {
            qb0 qb0Var = (qb0) ((b43) obj);
            if (this.a.equals(qb0Var.a)) {
                String str = qb0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(qb0Var.c)) {
                        b43 b43Var = qb0Var.d;
                        b43 b43Var2 = this.d;
                        if (b43Var2 != null ? b43Var2.equals(b43Var) : b43Var == null) {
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
        b43 b43Var = this.d;
        return ((hashCode2 ^ (b43Var != null ? b43Var.hashCode() : 0)) * 1000003) ^ this.e;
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
        return uwb.j(sb, this.e, "}");
    }
}
