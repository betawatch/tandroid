// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hb0 extends js9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public hb0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            g7d.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            g7d.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            g7d.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof js9)) {
            return false;
        }
        hb0 hb0Var = (hb0) ((js9) obj);
        return this.b.equals(hb0Var.b) && this.c.equals(hb0Var.c) && this.d.equals(hb0Var.d) && this.e.equals(hb0Var.e) && this.f == hb0Var.f;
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
        return my6.p(sb, this.f, "}");
    }
}
