// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ua0 extends s43 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final fb0 k;
    public final ab0 l;
    public final xa0 m;

    public ua0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, fb0 fb0Var, ab0 ab0Var, xa0 xa0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = fb0Var;
        this.l = ab0Var;
        this.m = xa0Var;
    }

    public final ta0 a() {
        ta0 ta0Var = new ta0();
        ta0Var.a = this.b;
        ta0Var.b = this.c;
        ta0Var.c = this.d;
        ta0Var.d = this.e;
        ta0Var.e = this.f;
        ta0Var.f = this.g;
        ta0Var.g = this.h;
        ta0Var.h = this.i;
        ta0Var.i = this.j;
        ta0Var.j = this.k;
        ta0Var.k = this.l;
        ta0Var.l = this.m;
        ta0Var.m = (byte) 1;
        return ta0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s43)) {
            return false;
        }
        ua0 ua0Var = (ua0) ((s43) obj);
        if (!this.b.equals(ua0Var.b) || !this.c.equals(ua0Var.c) || this.d != ua0Var.d || !this.e.equals(ua0Var.e)) {
            return false;
        }
        String str = ua0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = ua0Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = ua0Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(ua0Var.i) || !this.j.equals(ua0Var.j)) {
            return false;
        }
        fb0 fb0Var = ua0Var.k;
        fb0 fb0Var2 = this.k;
        if (fb0Var2 == null) {
            if (fb0Var != null) {
                return false;
            }
        } else if (!fb0Var2.equals(fb0Var)) {
            return false;
        }
        ab0 ab0Var = ua0Var.l;
        ab0 ab0Var2 = this.l;
        if (ab0Var2 == null) {
            if (ab0Var != null) {
                return false;
            }
        } else if (!ab0Var2.equals(ab0Var)) {
            return false;
        }
        xa0 xa0Var = ua0Var.m;
        xa0 xa0Var2 = this.m;
        return xa0Var2 == null ? xa0Var == null : xa0Var2.equals(xa0Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        fb0 fb0Var = this.k;
        int hashCode5 = (hashCode4 ^ (fb0Var == null ? 0 : fb0Var.hashCode())) * 1000003;
        ab0 ab0Var = this.l;
        int hashCode6 = (hashCode5 ^ (ab0Var == null ? 0 : ab0Var.hashCode())) * 1000003;
        xa0 xa0Var = this.m;
        return hashCode6 ^ (xa0Var != null ? xa0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
