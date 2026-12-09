// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k90 extends i23 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final v90 k;
    public final q90 l;
    public final n90 m;

    public k90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, v90 v90Var, q90 q90Var, n90 n90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = v90Var;
        this.l = q90Var;
        this.m = n90Var;
    }

    public final j90 a() {
        j90 j90Var = new j90();
        j90Var.a = this.b;
        j90Var.b = this.c;
        j90Var.c = this.d;
        j90Var.d = this.e;
        j90Var.e = this.f;
        j90Var.f = this.g;
        j90Var.g = this.h;
        j90Var.h = this.i;
        j90Var.i = this.j;
        j90Var.j = this.k;
        j90Var.k = this.l;
        j90Var.l = this.m;
        j90Var.m = (byte) 1;
        return j90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i23)) {
            return false;
        }
        k90 k90Var = (k90) ((i23) obj);
        if (!this.b.equals(k90Var.b) || !this.c.equals(k90Var.c) || this.d != k90Var.d || !this.e.equals(k90Var.e)) {
            return false;
        }
        String str = k90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = k90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = k90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(k90Var.i) || !this.j.equals(k90Var.j)) {
            return false;
        }
        v90 v90Var = k90Var.k;
        v90 v90Var2 = this.k;
        if (v90Var2 == null) {
            if (v90Var != null) {
                return false;
            }
        } else if (!v90Var2.equals(v90Var)) {
            return false;
        }
        q90 q90Var = k90Var.l;
        q90 q90Var2 = this.l;
        if (q90Var2 == null) {
            if (q90Var != null) {
                return false;
            }
        } else if (!q90Var2.equals(q90Var)) {
            return false;
        }
        n90 n90Var = k90Var.m;
        n90 n90Var2 = this.m;
        return n90Var2 == null ? n90Var == null : n90Var2.equals(n90Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        v90 v90Var = this.k;
        int hashCode5 = (hashCode4 ^ (v90Var == null ? 0 : v90Var.hashCode())) * 1000003;
        q90 q90Var = this.l;
        int hashCode6 = (hashCode5 ^ (q90Var == null ? 0 : q90Var.hashCode())) * 1000003;
        n90 n90Var = this.m;
        return hashCode6 ^ (n90Var != null ? n90Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
