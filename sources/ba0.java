// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ba0 extends n13 {
    public final String a;
    public final String b;
    public final List c;
    public final n13 d;
    public final int e;

    public ba0(String str, String str2, List list, n13 n13Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = n13Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n13) {
            ba0 ba0Var = (ba0) ((n13) obj);
            if (this.a.equals(ba0Var.a)) {
                String str = ba0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(ba0Var.c)) {
                        n13 n13Var = ba0Var.d;
                        n13 n13Var2 = this.d;
                        if (n13Var2 != null ? n13Var2.equals(n13Var) : n13Var == null) {
                            if (this.e == ba0Var.e) {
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
        n13 n13Var = this.d;
        return ((hashCode2 ^ (n13Var != null ? n13Var.hashCode() : 0)) * 1000003) ^ this.e;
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
        return to9.l(sb, this.e, "}");
    }
}
