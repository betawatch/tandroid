// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gc0 extends lm9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public gc0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            tag.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            tag.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            tag.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lm9)) {
            return false;
        }
        gc0 gc0Var = (gc0) ((lm9) obj);
        return this.b.equals(gc0Var.b) && this.c.equals(gc0Var.c) && this.d.equals(gc0Var.d) && this.e.equals(gc0Var.e) && this.f == gc0Var.f;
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
        return tm6.s(sb, this.f, "}");
    }
}
