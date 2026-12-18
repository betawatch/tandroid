// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j47 {
    public final boolean a;
    public final String b;
    public final String c;

    public j47(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j47.class != obj.getClass()) {
            return false;
        }
        j47 j47Var = (j47) obj;
        return this.a == j47Var.a && Objects.equals(this.b, j47Var.b) && Objects.equals(this.c, j47Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
