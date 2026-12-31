// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mc0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final e17 f;

    /* JADX WARN: Multi-variable type inference failed */
    public mc0(String str, String str2, String str3, String str4, int i, e17 e17Var) {
        if (str == null) {
            scg.i("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            scg.i("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            scg.i("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            scg.i("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = e17Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mc0) {
            mc0 mc0Var = (mc0) obj;
            return this.a.equals(mc0Var.a) && this.b.equals(mc0Var.b) && this.c.equals(mc0Var.c) && this.d.equals(mc0Var.d) && this.e == mc0Var.e && this.f == mc0Var.f;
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
