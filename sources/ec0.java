// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ec0 extends x2a {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public ec0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            ild.c("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            ild.c("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            ild.c("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x2a)) {
            return false;
        }
        ec0 ec0Var = (ec0) ((x2a) obj);
        return this.b.equals(ec0Var.b) && this.c.equals(ec0Var.c) && this.d.equals(ec0Var.d) && this.e.equals(ec0Var.e) && this.f == ec0Var.f;
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return hashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", variantId=");
        sb.append(this.e);
        sb.append(", templateVersion=");
        return ny6.p(sb, this.f, "}");
    }
}
