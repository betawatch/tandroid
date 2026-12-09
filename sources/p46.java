// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p46 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = wkc.a;
        c = "0";
        d = "1";
    }

    public p46(String str, String str2) {
        this.a = wkc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p46.class == obj.getClass()) {
            p46 p46Var = (p46) obj;
            if (Objects.equals(this.a, p46Var.a) && Objects.equals(this.b, p46Var.b)) {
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
        return k10.k(sb, this.b, "' }");
    }
}
