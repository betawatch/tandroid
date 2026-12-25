// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jd0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final la7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public jd0(String str, String str2, String str3, String str4, int i, la7 la7Var) {
        if (str == null) {
            pod.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            pod.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            pod.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            pod.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = la7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jd0) {
            jd0 jd0Var = (jd0) obj;
            return this.a.equals(jd0Var.a) && this.b.equals(jd0Var.b) && this.c.equals(jd0Var.c) && this.d.equals(jd0Var.d) && this.e == jd0Var.e && this.f == jd0Var.f;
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
