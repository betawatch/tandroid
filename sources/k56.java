// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class k56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = nmc.a;
        c = "0";
        d = "1";
    }

    public k56(String str, String str2) {
        this.a = nmc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k56.class == obj.getClass()) {
            k56 k56Var = (k56) obj;
            if (Objects.equals(this.a, k56Var.a) && Objects.equals(this.b, k56Var.b)) {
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
        return o40.l(sb, this.b, "' }");
    }
}
