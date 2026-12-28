// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ea0 extends x13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final pa0 k;
    public final ka0 l;
    public final ha0 m;

    public ea0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, pa0 pa0Var, ka0 ka0Var, ha0 ha0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = pa0Var;
        this.l = ka0Var;
        this.m = ha0Var;
    }

    public final da0 a() {
        da0 da0Var = new da0();
        da0Var.a = this.b;
        da0Var.b = this.c;
        da0Var.c = this.d;
        da0Var.d = this.e;
        da0Var.e = this.f;
        da0Var.f = this.g;
        da0Var.g = this.h;
        da0Var.h = this.i;
        da0Var.i = this.j;
        da0Var.j = this.k;
        da0Var.k = this.l;
        da0Var.l = this.m;
        da0Var.m = (byte) 1;
        return da0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x13)) {
            return false;
        }
        ea0 ea0Var = (ea0) ((x13) obj);
        if (!this.b.equals(ea0Var.b) || !this.c.equals(ea0Var.c) || this.d != ea0Var.d || !this.e.equals(ea0Var.e)) {
            return false;
        }
        String str = ea0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = ea0Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = ea0Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(ea0Var.i) || !this.j.equals(ea0Var.j)) {
            return false;
        }
        pa0 pa0Var = ea0Var.k;
        pa0 pa0Var2 = this.k;
        if (pa0Var2 == null) {
            if (pa0Var != null) {
                return false;
            }
        } else if (!pa0Var2.equals(pa0Var)) {
            return false;
        }
        ka0 ka0Var = ea0Var.l;
        ka0 ka0Var2 = this.l;
        if (ka0Var2 == null) {
            if (ka0Var != null) {
                return false;
            }
        } else if (!ka0Var2.equals(ka0Var)) {
            return false;
        }
        ha0 ha0Var = ea0Var.m;
        ha0 ha0Var2 = this.m;
        return ha0Var2 == null ? ha0Var == null : ha0Var2.equals(ha0Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        pa0 pa0Var = this.k;
        int hashCode5 = (hashCode4 ^ (pa0Var == null ? 0 : pa0Var.hashCode())) * 1000003;
        ka0 ka0Var = this.l;
        int hashCode6 = (hashCode5 ^ (ka0Var == null ? 0 : ka0Var.hashCode())) * 1000003;
        ha0 ha0Var = this.m;
        return hashCode6 ^ (ha0Var != null ? ha0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
