// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ka0 extends qq9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public ka0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            p4d.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            p4d.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            p4d.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qq9)) {
            return false;
        }
        ka0 ka0Var = (ka0) ((qq9) obj);
        return this.b.equals(ka0Var.b) && this.c.equals(ka0Var.c) && this.d.equals(ka0Var.d) && this.e.equals(ka0Var.e) && this.f == ka0Var.f;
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
        return uv6.q(sb, this.f, "}");
    }
}
