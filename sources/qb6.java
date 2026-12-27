// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qb6 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ufe.a;
        c = "0";
        d = "1";
    }

    public qb6(String str, String str2) {
        this.a = ufe.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qb6.class == obj.getClass()) {
            qb6 qb6Var = (qb6) obj;
            if (Objects.equals(this.a, qb6Var.a) && Objects.equals(this.b, qb6Var.b)) {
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
        return w50.k(sb, this.b, "' }");
    }
}
