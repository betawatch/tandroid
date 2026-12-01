// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ua0 extends sr9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public ua0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            s5d.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            s5d.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            s5d.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sr9)) {
            return false;
        }
        ua0 ua0Var = (ua0) ((sr9) obj);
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
        return sw6.q(sb, this.f, "}");
    }
}
