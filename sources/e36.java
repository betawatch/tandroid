// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e36 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = wjc.a;
        c = "0";
        d = "1";
    }

    public e36(String str, String str2) {
        this.a = wjc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e36.class == obj.getClass()) {
            e36 e36Var = (e36) obj;
            if (Objects.equals(this.a, e36Var.a) && Objects.equals(this.b, e36Var.b)) {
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
