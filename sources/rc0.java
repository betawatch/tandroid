// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rc0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final gj2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public rc0(String str, String str2, String str3, String str4, int i, gj2 gj2Var) {
        if (str == null) {
            i3g.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            i3g.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            i3g.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            i3g.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = gj2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rc0) {
            rc0 rc0Var = (rc0) obj;
            return this.a.equals(rc0Var.a) && this.b.equals(rc0Var.b) && this.c.equals(rc0Var.c) && this.d.equals(rc0Var.d) && this.e == rc0Var.e && this.f == rc0Var.f;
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
