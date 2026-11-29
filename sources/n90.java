// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class n90 extends g13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final o90 g;
    public final na0 h;
    public final ma0 i;
    public final r90 j;
    public final List k;
    public final int l;

    public n90(String str, String str2, String str3, long j, Long l, boolean z, o90 o90Var, na0 na0Var, ma0 ma0Var, r90 r90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = o90Var;
        this.h = na0Var;
        this.i = ma0Var;
        this.j = r90Var;
        this.k = list;
        this.l = i;
    }

    public final m90 a() {
        m90 m90Var = new m90();
        m90Var.a = this.a;
        m90Var.b = this.b;
        m90Var.c = this.c;
        m90Var.d = this.d;
        m90Var.e = this.e;
        m90Var.f = this.f;
        m90Var.g = this.g;
        m90Var.h = this.h;
        m90Var.i = this.i;
        m90Var.j = this.j;
        m90Var.k = this.k;
        m90Var.l = this.l;
        m90Var.m = (byte) 7;
        return m90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g13)) {
            return false;
        }
        n90 n90Var = (n90) ((g13) obj);
        if (!this.a.equals(n90Var.a) || !this.b.equals(n90Var.b)) {
            return false;
        }
        String str = n90Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != n90Var.d) {
            return false;
        }
        Long l = n90Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != n90Var.f || !this.g.equals(n90Var.g)) {
            return false;
        }
        na0 na0Var = n90Var.h;
        na0 na0Var2 = this.h;
        if (na0Var2 == null) {
            if (na0Var != null) {
                return false;
            }
        } else if (!na0Var2.equals(na0Var)) {
            return false;
        }
        ma0 ma0Var = n90Var.i;
        ma0 ma0Var2 = this.i;
        if (ma0Var2 == null) {
            if (ma0Var != null) {
                return false;
            }
        } else if (!ma0Var2.equals(ma0Var)) {
            return false;
        }
        r90 r90Var = n90Var.j;
        r90 r90Var2 = this.j;
        if (r90Var2 == null) {
            if (r90Var != null) {
                return false;
            }
        } else if (!r90Var2.equals(r90Var)) {
            return false;
        }
        List list = n90Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == n90Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        na0 na0Var = this.h;
        int hashCode4 = (hashCode3 ^ (na0Var == null ? 0 : na0Var.hashCode())) * 1000003;
        ma0 ma0Var = this.i;
        int hashCode5 = (hashCode4 ^ (ma0Var == null ? 0 : ma0Var.hashCode())) * 1000003;
        r90 r90Var = this.j;
        int hashCode6 = (hashCode5 ^ (r90Var == null ? 0 : r90Var.hashCode())) * 1000003;
        List list = this.k;
        return ((hashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return mk9.l(sb, this.l, "}");
    }
}
