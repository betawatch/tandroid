// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f90 extends d23 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final q90 k;
    public final l90 l;
    public final i90 m;

    public f90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, q90 q90Var, l90 l90Var, i90 i90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = q90Var;
        this.l = l90Var;
        this.m = i90Var;
    }

    public final e90 a() {
        e90 e90Var = new e90();
        e90Var.a = this.b;
        e90Var.b = this.c;
        e90Var.c = this.d;
        e90Var.d = this.e;
        e90Var.e = this.f;
        e90Var.f = this.g;
        e90Var.g = this.h;
        e90Var.h = this.i;
        e90Var.i = this.j;
        e90Var.j = this.k;
        e90Var.k = this.l;
        e90Var.l = this.m;
        e90Var.m = (byte) 1;
        return e90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d23)) {
            return false;
        }
        f90 f90Var = (f90) ((d23) obj);
        if (!this.b.equals(f90Var.b) || !this.c.equals(f90Var.c) || this.d != f90Var.d || !this.e.equals(f90Var.e)) {
            return false;
        }
        String str = f90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = f90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = f90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(f90Var.i) || !this.j.equals(f90Var.j)) {
            return false;
        }
        q90 q90Var = f90Var.k;
        q90 q90Var2 = this.k;
        if (q90Var2 == null) {
            if (q90Var != null) {
                return false;
            }
        } else if (!q90Var2.equals(q90Var)) {
            return false;
        }
        l90 l90Var = f90Var.l;
        l90 l90Var2 = this.l;
        if (l90Var2 == null) {
            if (l90Var != null) {
                return false;
            }
        } else if (!l90Var2.equals(l90Var)) {
            return false;
        }
        i90 i90Var = f90Var.m;
        i90 i90Var2 = this.m;
        return i90Var2 == null ? i90Var == null : i90Var2.equals(i90Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        q90 q90Var = this.k;
        int hashCode5 = (hashCode4 ^ (q90Var == null ? 0 : q90Var.hashCode())) * 1000003;
        l90 l90Var = this.l;
        int hashCode6 = (hashCode5 ^ (l90Var == null ? 0 : l90Var.hashCode())) * 1000003;
        i90 i90Var = this.m;
        return hashCode6 ^ (i90Var != null ? i90Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
