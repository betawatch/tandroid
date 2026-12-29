// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pa0 extends x13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final qa0 g;
    public final pb0 h;
    public final ob0 i;
    public final ta0 j;
    public final List k;
    public final int l;

    public pa0(String str, String str2, String str3, long j, Long l, boolean z, qa0 qa0Var, pb0 pb0Var, ob0 ob0Var, ta0 ta0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = qa0Var;
        this.h = pb0Var;
        this.i = ob0Var;
        this.j = ta0Var;
        this.k = list;
        this.l = i;
    }

    public final oa0 a() {
        oa0 oa0Var = new oa0();
        oa0Var.a = this.a;
        oa0Var.b = this.b;
        oa0Var.c = this.c;
        oa0Var.d = this.d;
        oa0Var.e = this.e;
        oa0Var.f = this.f;
        oa0Var.g = this.g;
        oa0Var.h = this.h;
        oa0Var.i = this.i;
        oa0Var.j = this.j;
        oa0Var.k = this.k;
        oa0Var.l = this.l;
        oa0Var.m = (byte) 7;
        return oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x13)) {
            return false;
        }
        pa0 pa0Var = (pa0) ((x13) obj);
        if (!this.a.equals(pa0Var.a) || !this.b.equals(pa0Var.b)) {
            return false;
        }
        String str = pa0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != pa0Var.d) {
            return false;
        }
        Long l = pa0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != pa0Var.f || !this.g.equals(pa0Var.g)) {
            return false;
        }
        pb0 pb0Var = pa0Var.h;
        pb0 pb0Var2 = this.h;
        if (pb0Var2 == null) {
            if (pb0Var != null) {
                return false;
            }
        } else if (!pb0Var2.equals(pb0Var)) {
            return false;
        }
        ob0 ob0Var = pa0Var.i;
        ob0 ob0Var2 = this.i;
        if (ob0Var2 == null) {
            if (ob0Var != null) {
                return false;
            }
        } else if (!ob0Var2.equals(ob0Var)) {
            return false;
        }
        ta0 ta0Var = pa0Var.j;
        ta0 ta0Var2 = this.j;
        if (ta0Var2 == null) {
            if (ta0Var != null) {
                return false;
            }
        } else if (!ta0Var2.equals(ta0Var)) {
            return false;
        }
        List list = pa0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == pa0Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        pb0 pb0Var = this.h;
        int hashCode4 = (hashCode3 ^ (pb0Var == null ? 0 : pb0Var.hashCode())) * 1000003;
        ob0 ob0Var = this.i;
        int hashCode5 = (hashCode4 ^ (ob0Var == null ? 0 : ob0Var.hashCode())) * 1000003;
        ta0 ta0Var = this.j;
        int hashCode6 = (hashCode5 ^ (ta0Var == null ? 0 : ta0Var.hashCode())) * 1000003;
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
        return mob.k(sb, this.l, "}");
    }
}
