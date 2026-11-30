// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i90 extends f03 {
    public final j90 a;
    public final String b;
    public final String c;
    public final long d;

    public i90(j90 j90Var, String str, String str2, long j) {
        this.a = j90Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f03)) {
            return false;
        }
        i90 i90Var = (i90) ((f03) obj);
        return this.a.equals(i90Var.a) && this.b.equals(i90Var.b) && this.c.equals(i90Var.c) && this.d == i90Var.d;
    }

    public final int hashCode() {
        int hashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        return hashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.a);
        sb.append(", parameterKey=");
        sb.append(this.b);
        sb.append(", parameterValue=");
        sb.append(this.c);
        sb.append(", templateVersion=");
        return uv6.p(sb, this.d, "}");
    }
}
