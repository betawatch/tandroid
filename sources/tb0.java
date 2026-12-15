// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tb0 extends xv9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public tb0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            xad.f("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            xad.f("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            xad.f("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xv9)) {
            return false;
        }
        tb0 tb0Var = (tb0) ((xv9) obj);
        return this.b.equals(tb0Var.b) && this.c.equals(tb0Var.c) && this.d.equals(tb0Var.d) && this.e.equals(tb0Var.e) && this.f == tb0Var.f;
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
        return d37.p(sb, this.f, "}");
    }
}
