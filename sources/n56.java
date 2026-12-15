// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = smc.a;
        c = "0";
        d = "1";
    }

    public n56(String str, String str2) {
        this.a = smc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n56.class == obj.getClass()) {
            n56 n56Var = (n56) obj;
            if (Objects.equals(this.a, n56Var.a) && Objects.equals(this.b, n56Var.b)) {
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
