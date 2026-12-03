// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final bj2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public nb0(String str, String str2, String str3, String str4, int i, bj2 bj2Var) {
        if (str == null) {
            h7d.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            h7d.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            h7d.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            h7d.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = bj2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nb0) {
            nb0 nb0Var = (nb0) obj;
            return this.a.equals(nb0Var.a) && this.b.equals(nb0Var.b) && this.c.equals(nb0Var.c) && this.d.equals(nb0Var.d) && this.e == nb0Var.e && this.f == nb0Var.f;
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
