// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lc0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final nf3 f;

    /* JADX WARN: Multi-variable type inference failed */
    public lc0(String str, String str2, String str3, String str4, int i, nf3 nf3Var) {
        if (str == null) {
            tag.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            tag.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            tag.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            tag.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = nf3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lc0) {
            lc0 lc0Var = (lc0) obj;
            return this.a.equals(lc0Var.a) && this.b.equals(lc0Var.b) && this.c.equals(lc0Var.c) && this.d.equals(lc0Var.d) && this.e == lc0Var.e && this.f == lc0Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
