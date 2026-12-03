// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ga0 extends t13 {
    public final ha0 a;
    public final String b;
    public final String c;
    public final long d;

    public ga0(ha0 ha0Var, String str, String str2, long j) {
        this.a = ha0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t13)) {
            return false;
        }
        ga0 ga0Var = (ga0) ((t13) obj);
        return this.a.equals(ga0Var.a) && this.b.equals(ga0Var.b) && this.c.equals(ga0Var.c) && this.d == ga0Var.d;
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
        return x07.p(sb, this.d, "}");
    }
}
