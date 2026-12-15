// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class l56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = pmc.a;
        c = "0";
        d = "1";
    }

    public l56(String str, String str2) {
        this.a = pmc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l56.class == obj.getClass()) {
            l56 l56Var = (l56) obj;
            if (Objects.equals(this.a, l56Var.a) && Objects.equals(this.b, l56Var.b)) {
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
