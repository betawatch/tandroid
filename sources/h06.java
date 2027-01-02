// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h06 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ojf.a;
        c = "0";
        d = "1";
    }

    public h06(String str, String str2) {
        this.a = ojf.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h06.class == obj.getClass()) {
            h06 h06Var = (h06) obj;
            if (Objects.equals(this.a, h06Var.a) && Objects.equals(this.b, h06Var.b)) {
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
        return b50.k(sb, this.b, "' }");
    }
}
