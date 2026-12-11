// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sb0 extends nu9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public sb0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            t8d.i("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            t8d.i("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            t8d.i("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nu9)) {
            return false;
        }
        sb0 sb0Var = (sb0) ((nu9) obj);
        return this.b.equals(sb0Var.b) && this.c.equals(sb0Var.c) && this.d.equals(sb0Var.d) && this.e.equals(sb0Var.e) && this.f == sb0Var.f;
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
        return xz6.p(sb, this.f, "}");
    }
}
