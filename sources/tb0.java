// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tb0 extends ux9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public tb0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            hed.f("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            hed.f("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            hed.f("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ux9)) {
            return false;
        }
        tb0 tb0Var = (tb0) ((ux9) obj);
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
        return j47.p(sb, this.f, "}");
    }
}
