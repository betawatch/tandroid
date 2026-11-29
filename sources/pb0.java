// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final si2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public pb0(String str, String str2, String str3, String str4, int i, si2 si2Var) {
        if (str == null) {
            w3d.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            w3d.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            w3d.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            w3d.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = si2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pb0) {
            pb0 pb0Var = (pb0) obj;
            return this.a.equals(pb0Var.a) && this.b.equals(pb0Var.b) && this.c.equals(pb0Var.c) && this.d.equals(pb0Var.d) && this.e == pb0Var.e && this.f == pb0Var.f;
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
