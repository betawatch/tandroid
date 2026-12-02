// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class m80 extends f13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final x80 k;
    public final s80 l;
    public final p80 m;

    public m80(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, x80 x80Var, s80 s80Var, p80 p80Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = x80Var;
        this.l = s80Var;
        this.m = p80Var;
    }

    public final l80 a() {
        l80 l80Var = new l80();
        l80Var.a = this.b;
        l80Var.b = this.c;
        l80Var.c = this.d;
        l80Var.d = this.e;
        l80Var.e = this.f;
        l80Var.f = this.g;
        l80Var.g = this.h;
        l80Var.h = this.i;
        l80Var.i = this.j;
        l80Var.j = this.k;
        l80Var.k = this.l;
        l80Var.l = this.m;
        l80Var.m = (byte) 1;
        return l80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f13)) {
            return false;
        }
        m80 m80Var = (m80) ((f13) obj);
        if (!this.b.equals(m80Var.b) || !this.c.equals(m80Var.c) || this.d != m80Var.d || !this.e.equals(m80Var.e)) {
            return false;
        }
        String str = m80Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = m80Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = m80Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(m80Var.i) || !this.j.equals(m80Var.j)) {
            return false;
        }
        x80 x80Var = m80Var.k;
        x80 x80Var2 = this.k;
        if (x80Var2 == null) {
            if (x80Var != null) {
                return false;
            }
        } else if (!x80Var2.equals(x80Var)) {
            return false;
        }
        s80 s80Var = m80Var.l;
        s80 s80Var2 = this.l;
        if (s80Var2 == null) {
            if (s80Var != null) {
                return false;
            }
        } else if (!s80Var2.equals(s80Var)) {
            return false;
        }
        p80 p80Var = m80Var.m;
        p80 p80Var2 = this.m;
        return p80Var2 == null ? p80Var == null : p80Var2.equals(p80Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        x80 x80Var = this.k;
        int hashCode5 = (hashCode4 ^ (x80Var == null ? 0 : x80Var.hashCode())) * 1000003;
        s80 s80Var = this.l;
        int hashCode6 = (hashCode5 ^ (s80Var == null ? 0 : s80Var.hashCode())) * 1000003;
        p80 p80Var = this.m;
        return hashCode6 ^ (p80Var != null ? p80Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
