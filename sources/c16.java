// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c16 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = egc.a;
        c = "0";
        d = "1";
    }

    public c16(String str, String str2) {
        this.a = egc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c16.class == obj.getClass()) {
            c16 c16Var = (c16) obj;
            if (Objects.equals(this.a, c16Var.a) && Objects.equals(this.b, c16Var.b)) {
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
        return b00.k(sb, this.b, "' }");
    }
}
