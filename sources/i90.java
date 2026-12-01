// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i90 extends p03 {
    public final String a;
    public final String b;
    public final List c;
    public final p03 d;
    public final int e;

    public i90(String str, String str2, List list, p03 p03Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = p03Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p03) {
            i90 i90Var = (i90) ((p03) obj);
            if (this.a.equals(i90Var.a)) {
                String str = i90Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(i90Var.c)) {
                        p03 p03Var = i90Var.d;
                        p03 p03Var2 = this.d;
                        if (p03Var2 != null ? p03Var2.equals(p03Var) : p03Var == null) {
                            if (this.e == i90Var.e) {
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
        p03 p03Var = this.d;
        return ((hashCode2 ^ (p03Var != null ? p03Var.hashCode() : 0)) * 1000003) ^ this.e;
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
        return mm9.k(sb, this.e, "}");
    }
}
