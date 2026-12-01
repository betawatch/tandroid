// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ua0 extends ur9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public ua0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            u5d.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            u5d.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            u5d.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ur9)) {
            return false;
        }
        ua0 ua0Var = (ua0) ((ur9) obj);
        return this.b.equals(ua0Var.b) && this.c.equals(ua0Var.c) && this.d.equals(ua0Var.d) && this.e.equals(ua0Var.e) && this.f == ua0Var.f;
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
        return rw6.q(sb, this.f, "}");
    }
}
