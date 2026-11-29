// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c90 extends h13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final n90 k;
    public final i90 l;
    public final f90 m;

    public c90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, n90 n90Var, i90 i90Var, f90 f90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = n90Var;
        this.l = i90Var;
        this.m = f90Var;
    }

    public final b90 a() {
        b90 b90Var = new b90();
        b90Var.a = this.b;
        b90Var.b = this.c;
        b90Var.c = this.d;
        b90Var.d = this.e;
        b90Var.e = this.f;
        b90Var.f = this.g;
        b90Var.g = this.h;
        b90Var.h = this.i;
        b90Var.i = this.j;
        b90Var.j = this.k;
        b90Var.k = this.l;
        b90Var.l = this.m;
        b90Var.m = (byte) 1;
        return b90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h13)) {
            return false;
        }
        c90 c90Var = (c90) ((h13) obj);
        if (!this.b.equals(c90Var.b) || !this.c.equals(c90Var.c) || this.d != c90Var.d || !this.e.equals(c90Var.e)) {
            return false;
        }
        String str = c90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = c90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = c90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(c90Var.i) || !this.j.equals(c90Var.j)) {
            return false;
        }
        n90 n90Var = c90Var.k;
        n90 n90Var2 = this.k;
        if (n90Var2 == null) {
            if (n90Var != null) {
                return false;
            }
        } else if (!n90Var2.equals(n90Var)) {
            return false;
        }
        i90 i90Var = c90Var.l;
        i90 i90Var2 = this.l;
        if (i90Var2 == null) {
            if (i90Var != null) {
                return false;
            }
        } else if (!i90Var2.equals(i90Var)) {
            return false;
        }
        f90 f90Var = c90Var.m;
        f90 f90Var2 = this.m;
        return f90Var2 == null ? f90Var == null : f90Var2.equals(f90Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        n90 n90Var = this.k;
        int hashCode5 = (hashCode4 ^ (n90Var == null ? 0 : n90Var.hashCode())) * 1000003;
        i90 i90Var = this.l;
        int hashCode6 = (hashCode5 ^ (i90Var == null ? 0 : i90Var.hashCode())) * 1000003;
        f90 f90Var = this.m;
        return hashCode6 ^ (f90Var != null ? f90Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
