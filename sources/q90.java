// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q90 extends c23 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final r90 g;
    public final qa0 h;
    public final pa0 i;
    public final u90 j;
    public final List k;
    public final int l;

    public q90(String str, String str2, String str3, long j, Long l, boolean z, r90 r90Var, qa0 qa0Var, pa0 pa0Var, u90 u90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = r90Var;
        this.h = qa0Var;
        this.i = pa0Var;
        this.j = u90Var;
        this.k = list;
        this.l = i;
    }

    public final p90 a() {
        p90 p90Var = new p90();
        p90Var.a = this.a;
        p90Var.b = this.b;
        p90Var.c = this.c;
        p90Var.d = this.d;
        p90Var.e = this.e;
        p90Var.f = this.f;
        p90Var.g = this.g;
        p90Var.h = this.h;
        p90Var.i = this.i;
        p90Var.j = this.j;
        p90Var.k = this.k;
        p90Var.l = this.l;
        p90Var.m = (byte) 7;
        return p90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c23)) {
            return false;
        }
        q90 q90Var = (q90) ((c23) obj);
        if (!this.a.equals(q90Var.a) || !this.b.equals(q90Var.b)) {
            return false;
        }
        String str = q90Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != q90Var.d) {
            return false;
        }
        Long l = q90Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != q90Var.f || !this.g.equals(q90Var.g)) {
            return false;
        }
        qa0 qa0Var = q90Var.h;
        qa0 qa0Var2 = this.h;
        if (qa0Var2 == null) {
            if (qa0Var != null) {
                return false;
            }
        } else if (!qa0Var2.equals(qa0Var)) {
            return false;
        }
        pa0 pa0Var = q90Var.i;
        pa0 pa0Var2 = this.i;
        if (pa0Var2 == null) {
            if (pa0Var != null) {
                return false;
            }
        } else if (!pa0Var2.equals(pa0Var)) {
            return false;
        }
        u90 u90Var = q90Var.j;
        u90 u90Var2 = this.j;
        if (u90Var2 == null) {
            if (u90Var != null) {
                return false;
            }
        } else if (!u90Var2.equals(u90Var)) {
            return false;
        }
        List list = q90Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == q90Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        qa0 qa0Var = this.h;
        int hashCode4 = (hashCode3 ^ (qa0Var == null ? 0 : qa0Var.hashCode())) * 1000003;
        pa0 pa0Var = this.i;
        int hashCode5 = (hashCode4 ^ (pa0Var == null ? 0 : pa0Var.hashCode())) * 1000003;
        u90 u90Var = this.j;
        int hashCode6 = (hashCode5 ^ (u90Var == null ? 0 : u90Var.hashCode())) * 1000003;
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
        return to9.l(sb, this.l, "}");
    }
}
