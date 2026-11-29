// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class u06 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ifc.a;
        c = "0";
        d = "1";
    }

    public u06(String str, String str2) {
        this.a = ifc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u06.class == obj.getClass()) {
            u06 u06Var = (u06) obj;
            if (Objects.equals(this.a, u06Var.a) && Objects.equals(this.b, u06Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        String str = this.a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return b10.k(sb, this.b, "' }");
    }
}
