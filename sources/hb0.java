// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hb0 extends ks9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public hb0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            h7d.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            h7d.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            h7d.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ks9)) {
            return false;
        }
        hb0 hb0Var = (hb0) ((ks9) obj);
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
        return ny6.p(sb, this.f, "}");
    }
}
