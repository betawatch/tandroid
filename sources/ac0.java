// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ac0 extends m43 {
    public final bc0 a;
    public final String b;
    public final String c;
    public final long d;

    public ac0(bc0 bc0Var, String str, String str2, long j) {
        this.a = bc0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m43)) {
            return false;
        }
        ac0 ac0Var = (ac0) ((m43) obj);
        return this.a.equals(ac0Var.a) && this.b.equals(ac0Var.b) && this.c.equals(ac0Var.c) && this.d == ac0Var.d;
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
        return qz6.q(sb, this.d, "}");
    }
}
