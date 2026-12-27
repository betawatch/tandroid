// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fb0 extends q43 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final gb0 g;
    public final fc0 h;
    public final ec0 i;
    public final jb0 j;
    public final List k;
    public final int l;

    public fb0(String str, String str2, String str3, long j, Long l, boolean z, gb0 gb0Var, fc0 fc0Var, ec0 ec0Var, jb0 jb0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = gb0Var;
        this.h = fc0Var;
        this.i = ec0Var;
        this.j = jb0Var;
        this.k = list;
        this.l = i;
    }

    public final eb0 a() {
        eb0 eb0Var = new eb0();
        eb0Var.a = this.a;
        eb0Var.b = this.b;
        eb0Var.c = this.c;
        eb0Var.d = this.d;
        eb0Var.e = this.e;
        eb0Var.f = this.f;
        eb0Var.g = this.g;
        eb0Var.h = this.h;
        eb0Var.i = this.i;
        eb0Var.j = this.j;
        eb0Var.k = this.k;
        eb0Var.l = this.l;
        eb0Var.m = (byte) 7;
        return eb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q43)) {
            return false;
        }
        fb0 fb0Var = (fb0) ((q43) obj);
        if (!this.a.equals(fb0Var.a) || !this.b.equals(fb0Var.b)) {
            return false;
        }
        String str = fb0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != fb0Var.d) {
            return false;
        }
        Long l = fb0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != fb0Var.f || !this.g.equals(fb0Var.g)) {
            return false;
        }
        fc0 fc0Var = fb0Var.h;
        fc0 fc0Var2 = this.h;
        if (fc0Var2 == null) {
            if (fc0Var != null) {
                return false;
            }
        } else if (!fc0Var2.equals(fc0Var)) {
            return false;
        }
        ec0 ec0Var = fb0Var.i;
        ec0 ec0Var2 = this.i;
        if (ec0Var2 == null) {
            if (ec0Var != null) {
                return false;
            }
        } else if (!ec0Var2.equals(ec0Var)) {
            return false;
        }
        jb0 jb0Var = fb0Var.j;
        jb0 jb0Var2 = this.j;
        if (jb0Var2 == null) {
            if (jb0Var != null) {
                return false;
            }
        } else if (!jb0Var2.equals(jb0Var)) {
            return false;
        }
        List list = fb0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == fb0Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        fc0 fc0Var = this.h;
        int hashCode4 = (hashCode3 ^ (fc0Var == null ? 0 : fc0Var.hashCode())) * 1000003;
        ec0 ec0Var = this.i;
        int hashCode5 = (hashCode4 ^ (ec0Var == null ? 0 : ec0Var.hashCode())) * 1000003;
        jb0 jb0Var = this.j;
        int hashCode6 = (hashCode5 ^ (jb0Var == null ? 0 : jb0Var.hashCode())) * 1000003;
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
        return uwb.j(sb, this.l, "}");
    }
}
