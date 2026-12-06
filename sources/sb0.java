// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final fj2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public sb0(String str, String str2, String str3, String str4, int i, fj2 fj2Var) {
        if (str == null) {
            i8d.i("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            i8d.i("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            i8d.i("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            i8d.i("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = fj2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sb0) {
            sb0 sb0Var = (sb0) obj;
            return this.a.equals(sb0Var.a) && this.b.equals(sb0Var.b) && this.c.equals(sb0Var.c) && this.d.equals(sb0Var.d) && this.e == sb0Var.e && this.f == sb0Var.f;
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
