// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ua0 extends ty2 {
    public final String a;
    public final String b;
    public final List c;
    public final ty2 d;
    public final int e;

    public ua0(String str, String str2, List list, ty2 ty2Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = ty2Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ty2) {
            ua0 ua0Var = (ua0) ((ty2) obj);
            if (this.a.equals(ua0Var.a)) {
                String str = ua0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(ua0Var.c)) {
                        ty2 ty2Var = ua0Var.d;
                        ty2 ty2Var2 = this.d;
                        if (ty2Var2 != null ? ty2Var2.equals(ty2Var) : ty2Var == null) {
                            if (this.e == ua0Var.e) {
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
        ty2 ty2Var = this.d;
        return ((hashCode2 ^ (ty2Var != null ? ty2Var.hashCode() : 0)) * 1000003) ^ this.e;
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
        return dja.k(sb, this.e, "}");
    }
}
