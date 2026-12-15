// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l90 extends s23 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final w90 k;
    public final r90 l;
    public final o90 m;

    public l90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, w90 w90Var, r90 r90Var, o90 o90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = w90Var;
        this.l = r90Var;
        this.m = o90Var;
    }

    public final k90 a() {
        k90 k90Var = new k90();
        k90Var.a = this.b;
        k90Var.b = this.c;
        k90Var.c = this.d;
        k90Var.d = this.e;
        k90Var.e = this.f;
        k90Var.f = this.g;
        k90Var.g = this.h;
        k90Var.h = this.i;
        k90Var.i = this.j;
        k90Var.j = this.k;
        k90Var.k = this.l;
        k90Var.l = this.m;
        k90Var.m = (byte) 1;
        return k90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s23)) {
            return false;
        }
        l90 l90Var = (l90) ((s23) obj);
        if (!this.b.equals(l90Var.b) || !this.c.equals(l90Var.c) || this.d != l90Var.d || !this.e.equals(l90Var.e)) {
            return false;
        }
        String str = l90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = l90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = l90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(l90Var.i) || !this.j.equals(l90Var.j)) {
            return false;
        }
        w90 w90Var = l90Var.k;
        w90 w90Var2 = this.k;
        if (w90Var2 == null) {
            if (w90Var != null) {
                return false;
            }
        } else if (!w90Var2.equals(w90Var)) {
            return false;
        }
        r90 r90Var = l90Var.l;
        r90 r90Var2 = this.l;
        if (r90Var2 == null) {
            if (r90Var != null) {
                return false;
            }
        } else if (!r90Var2.equals(r90Var)) {
            return false;
        }
        o90 o90Var = l90Var.m;
        o90 o90Var2 = this.m;
        return o90Var2 == null ? o90Var == null : o90Var2.equals(o90Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        w90 w90Var = this.k;
        int hashCode5 = (hashCode4 ^ (w90Var == null ? 0 : w90Var.hashCode())) * 1000003;
        r90 r90Var = this.l;
        int hashCode6 = (hashCode5 ^ (r90Var == null ? 0 : r90Var.hashCode())) * 1000003;
        o90 o90Var = this.m;
        return hashCode6 ^ (o90Var != null ? o90Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
