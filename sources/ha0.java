// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ha0 extends w33 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final ia0 g;
    public final hb0 h;
    public final gb0 i;
    public final la0 j;
    public final List k;
    public final int l;

    public ha0(String str, String str2, String str3, long j, Long l, boolean z, ia0 ia0Var, hb0 hb0Var, gb0 gb0Var, la0 la0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = ia0Var;
        this.h = hb0Var;
        this.i = gb0Var;
        this.j = la0Var;
        this.k = list;
        this.l = i;
    }

    public final ga0 a() {
        ga0 ga0Var = new ga0();
        ga0Var.a = this.a;
        ga0Var.b = this.b;
        ga0Var.c = this.c;
        ga0Var.d = this.d;
        ga0Var.e = this.e;
        ga0Var.f = this.f;
        ga0Var.g = this.g;
        ga0Var.h = this.h;
        ga0Var.i = this.i;
        ga0Var.j = this.j;
        ga0Var.k = this.k;
        ga0Var.l = this.l;
        ga0Var.m = (byte) 7;
        return ga0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w33)) {
            return false;
        }
        ha0 ha0Var = (ha0) ((w33) obj);
        if (!this.a.equals(ha0Var.a) || !this.b.equals(ha0Var.b)) {
            return false;
        }
        String str = ha0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != ha0Var.d) {
            return false;
        }
        Long l = ha0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != ha0Var.f || !this.g.equals(ha0Var.g)) {
            return false;
        }
        hb0 hb0Var = ha0Var.h;
        hb0 hb0Var2 = this.h;
        if (hb0Var2 == null) {
            if (hb0Var != null) {
                return false;
            }
        } else if (!hb0Var2.equals(hb0Var)) {
            return false;
        }
        gb0 gb0Var = ha0Var.i;
        gb0 gb0Var2 = this.i;
        if (gb0Var2 == null) {
            if (gb0Var != null) {
                return false;
            }
        } else if (!gb0Var2.equals(gb0Var)) {
            return false;
        }
        la0 la0Var = ha0Var.j;
        la0 la0Var2 = this.j;
        if (la0Var2 == null) {
            if (la0Var != null) {
                return false;
            }
        } else if (!la0Var2.equals(la0Var)) {
            return false;
        }
        List list = ha0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == ha0Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        hb0 hb0Var = this.h;
        int hashCode4 = (hashCode3 ^ (hb0Var == null ? 0 : hb0Var.hashCode())) * 1000003;
        gb0 gb0Var = this.i;
        int hashCode5 = (hashCode4 ^ (gb0Var == null ? 0 : gb0Var.hashCode())) * 1000003;
        la0 la0Var = this.j;
        int hashCode6 = (hashCode5 ^ (la0Var == null ? 0 : la0Var.hashCode())) * 1000003;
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
        return cyb.h(sb, this.l, "}");
    }
}
