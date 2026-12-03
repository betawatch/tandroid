// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class v26 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = hic.a;
        c = "0";
        d = "1";
    }

    public v26(String str, String str2) {
        this.a = hic.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v26.class == obj.getClass()) {
            v26 v26Var = (v26) obj;
            if (Objects.equals(this.a, v26Var.a) && Objects.equals(this.b, v26Var.b)) {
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
        return a10.k(sb, this.b, "' }");
    }
}
