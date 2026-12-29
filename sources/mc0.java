// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mc0 extends rw9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public mc0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            i3g.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            i3g.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            i3g.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rw9)) {
            return false;
        }
        mc0 mc0Var = (mc0) ((rw9) obj);
        return this.b.equals(mc0Var.b) && this.c.equals(mc0Var.c) && this.d.equals(mc0Var.d) && this.e.equals(mc0Var.e) && this.f == mc0Var.f;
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
        return zt6.r(sb, this.f, "}");
    }
}
