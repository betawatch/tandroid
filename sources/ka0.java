// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ka0 extends i03 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final la0 g;
    public final kb0 h;
    public final jb0 i;
    public final oa0 j;
    public final List k;
    public final int l;

    public ka0(String str, String str2, String str3, long j, Long l, boolean z, la0 la0Var, kb0 kb0Var, jb0 jb0Var, oa0 oa0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = la0Var;
        this.h = kb0Var;
        this.i = jb0Var;
        this.j = oa0Var;
        this.k = list;
        this.l = i;
    }

    public final ja0 a() {
        ja0 ja0Var = new ja0();
        ja0Var.a = this.a;
        ja0Var.b = this.b;
        ja0Var.c = this.c;
        ja0Var.d = this.d;
        ja0Var.e = this.e;
        ja0Var.f = this.f;
        ja0Var.g = this.g;
        ja0Var.h = this.h;
        ja0Var.i = this.i;
        ja0Var.j = this.j;
        ja0Var.k = this.k;
        ja0Var.l = this.l;
        ja0Var.m = (byte) 7;
        return ja0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i03)) {
            return false;
        }
        ka0 ka0Var = (ka0) ((i03) obj);
        if (!this.a.equals(ka0Var.a) || !this.b.equals(ka0Var.b)) {
            return false;
        }
        String str = ka0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != ka0Var.d) {
            return false;
        }
        Long l = ka0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != ka0Var.f || !this.g.equals(ka0Var.g)) {
            return false;
        }
        kb0 kb0Var = ka0Var.h;
        kb0 kb0Var2 = this.h;
        if (kb0Var2 == null) {
            if (kb0Var != null) {
                return false;
            }
        } else if (!kb0Var2.equals(kb0Var)) {
            return false;
        }
        jb0 jb0Var = ka0Var.i;
        jb0 jb0Var2 = this.i;
        if (jb0Var2 == null) {
            if (jb0Var != null) {
                return false;
            }
        } else if (!jb0Var2.equals(jb0Var)) {
            return false;
        }
        oa0 oa0Var = ka0Var.j;
        oa0 oa0Var2 = this.j;
        if (oa0Var2 == null) {
            if (oa0Var != null) {
                return false;
            }
        } else if (!oa0Var2.equals(oa0Var)) {
            return false;
        }
        List list = ka0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == ka0Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        kb0 kb0Var = this.h;
        int hashCode4 = (hashCode3 ^ (kb0Var == null ? 0 : kb0Var.hashCode())) * 1000003;
        jb0 jb0Var = this.i;
        int hashCode5 = (hashCode4 ^ (jb0Var == null ? 0 : jb0Var.hashCode())) * 1000003;
        oa0 oa0Var = this.j;
        int hashCode6 = (hashCode5 ^ (oa0Var == null ? 0 : oa0Var.hashCode())) * 1000003;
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
        return loa.l(sb, this.l, "}");
    }
}
