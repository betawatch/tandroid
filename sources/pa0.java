// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pa0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final vz6 f;

    /* JADX WARN: Multi-variable type inference failed */
    public pa0(String str, String str2, String str3, String str4, int i, vz6 vz6Var) {
        if (str == null) {
            p4d.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            p4d.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            p4d.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            p4d.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = vz6Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pa0) {
            pa0 pa0Var = (pa0) obj;
            return this.a.equals(pa0Var.a) && this.b.equals(pa0Var.b) && this.c.equals(pa0Var.c) && this.d.equals(pa0Var.d) && this.e == pa0Var.e && this.f == pa0Var.f;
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
