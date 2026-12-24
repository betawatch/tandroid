// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ac6 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ayc.a;
        c = "0";
        d = "1";
    }

    public ac6(String str, String str2) {
        this.a = ayc.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ac6.class == obj.getClass()) {
            ac6 ac6Var = (ac6) obj;
            if (Objects.equals(this.a, ac6Var.a) && Objects.equals(this.b, ac6Var.b)) {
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
        return y50.k(sb, this.b, "' }");
    }
}
