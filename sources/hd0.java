// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hd0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final sa7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public hd0(String str, String str2, String str3, String str4, int i, sa7 sa7Var) {
        if (str == null) {
            yaf.i("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            yaf.i("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            yaf.i("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            yaf.i("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = sa7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hd0) {
            hd0 hd0Var = (hd0) obj;
            return this.a.equals(hd0Var.a) && this.b.equals(hd0Var.b) && this.c.equals(hd0Var.c) && this.d.equals(hd0Var.d) && this.e == hd0Var.e && this.f == hd0Var.f;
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
