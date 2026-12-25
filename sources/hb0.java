// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hb0 extends x43 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final ib0 g;
    public final hc0 h;
    public final gc0 i;
    public final lb0 j;
    public final List k;
    public final int l;

    public hb0(String str, String str2, String str3, long j, Long l, boolean z, ib0 ib0Var, hc0 hc0Var, gc0 gc0Var, lb0 lb0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = ib0Var;
        this.h = hc0Var;
        this.i = gc0Var;
        this.j = lb0Var;
        this.k = list;
        this.l = i;
    }

    public final gb0 a() {
        gb0 gb0Var = new gb0();
        gb0Var.a = this.a;
        gb0Var.b = this.b;
        gb0Var.c = this.c;
        gb0Var.d = this.d;
        gb0Var.e = this.e;
        gb0Var.f = this.f;
        gb0Var.g = this.g;
        gb0Var.h = this.h;
        gb0Var.i = this.i;
        gb0Var.j = this.j;
        gb0Var.k = this.k;
        gb0Var.l = this.l;
        gb0Var.m = (byte) 7;
        return gb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x43)) {
            return false;
        }
        hb0 hb0Var = (hb0) ((x43) obj);
        if (!this.a.equals(hb0Var.a) || !this.b.equals(hb0Var.b)) {
            return false;
        }
        String str = hb0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != hb0Var.d) {
            return false;
        }
        Long l = hb0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != hb0Var.f || !this.g.equals(hb0Var.g)) {
            return false;
        }
        hc0 hc0Var = hb0Var.h;
        hc0 hc0Var2 = this.h;
        if (hc0Var2 == null) {
            if (hc0Var != null) {
                return false;
            }
        } else if (!hc0Var2.equals(hc0Var)) {
            return false;
        }
        gc0 gc0Var = hb0Var.i;
        gc0 gc0Var2 = this.i;
        if (gc0Var2 == null) {
            if (gc0Var != null) {
                return false;
            }
        } else if (!gc0Var2.equals(gc0Var)) {
            return false;
        }
        lb0 lb0Var = hb0Var.j;
        lb0 lb0Var2 = this.j;
        if (lb0Var2 == null) {
            if (lb0Var != null) {
                return false;
            }
        } else if (!lb0Var2.equals(lb0Var)) {
            return false;
        }
        List list = hb0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == hb0Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        hc0 hc0Var = this.h;
        int hashCode4 = (hashCode3 ^ (hc0Var == null ? 0 : hc0Var.hashCode())) * 1000003;
        gc0 gc0Var = this.i;
        int hashCode5 = (hashCode4 ^ (gc0Var == null ? 0 : gc0Var.hashCode())) * 1000003;
        lb0 lb0Var = this.j;
        int hashCode6 = (hashCode5 ^ (lb0Var == null ? 0 : lb0Var.hashCode())) * 1000003;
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
        return bxb.j(sb, this.l, "}");
    }
}
