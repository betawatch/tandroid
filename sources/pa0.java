// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pa0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final uy6 f;

    /* JADX WARN: Multi-variable type inference failed */
    public pa0(String str, String str2, String str3, String str4, int i, uy6 uy6Var) {
        if (str == null) {
            m6d.h("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            m6d.h("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            m6d.h("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            m6d.h("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = uy6Var;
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
